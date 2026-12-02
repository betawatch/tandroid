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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class px8 extends lc9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public ox8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public ns8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public px8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (!zg7.s1(i).L3() || ygc.h(i).p()) {
            return i2 == -1 || zg7.s1(i).E0.get(i2, -1) != -1;
        }
        return false;
    }

    public static ox8[] H(final e eVar) {
        ox8 ox8Var;
        ox8 ox8Var2;
        ox8 ox8Var3;
        ox8 ox8Var4;
        ox8 ox8Var5;
        ox8 ox8Var6;
        ox8 ox8Var7;
        ox8 ox8Var8;
        ox8 ox8Var9;
        ox8 ox8Var10;
        ox8 ox8Var11;
        ox8 ox8Var12;
        ox8 ox8Var13;
        ox8 ox8Var14;
        ox8 ox8Var15;
        ox8 ox8Var16;
        ox8 ox8Var17;
        ox8 ox8Var18;
        ox8 ox8Var19;
        ox8 ox8Var20;
        final int currentAccount = eVar.getCurrentAccount();
        ox8 ox8Var21 = new ox8(500, pf6.L0(2131751221), 0, new ns8(eVar, eVar.getResourceProvider(), (byte) 18));
        final byte b = 28;
        ox8 ox8Var22 = new ox8(501, pf6.L0(2131752510), 0, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                e eVar2 = eVar;
                switch (b2) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var22.h = "tg://settings/edit/change-number";
        final byte b2 = 10;
        ox8 ox8Var23 = new ox8(502, pf6.L0(2131754461), 0, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b3) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var23.h = "tg://settings/edit/add-account";
        final byte b3 = 21;
        ox8 ox8Var24 = new ox8(1, pf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var24.h = "tg://settings/notifications";
        ox8 ox8Var25 = new ox8(2, pf6.L0(2131747592), pf6.L0(2131747636), R.drawable.msg_notifications, new nx8(eVar, (byte) 3));
        ox8Var25.h = "tg://settings/notifications/private-chats";
        ox8 ox8Var26 = new ox8(3, pf6.L0(2131747621), pf6.L0(2131747636), R.drawable.msg_notifications, new nx8(eVar, (byte) 15));
        ox8Var26.h = "tg://settings/notifications/groups";
        ox8 ox8Var27 = new ox8(4, pf6.L0(2131747635), pf6.L0(2131747636), R.drawable.msg_notifications, new ax1(eVar, (byte) 11));
        ox8Var27.h = "tg://settings/notifications/channels";
        ox8 ox8Var28 = new ox8(5, pf6.L0(2131742917), "callsSectionRow", pf6.L0(2131747636), R.drawable.msg_notifications, new ax1(eVar, (byte) 23));
        final byte b4 = 5;
        ox8 ox8Var29 = new ox8(6, pf6.L0(2131753718), "badgeNumberSection", pf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b5 = 17;
        ox8 ox8Var30 = new ox8(7, pf6.L0(2131748965), "inappSectionRow", pf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8 ox8Var31 = new ox8(8, pf6.L0(2131751747), "contactJoinedRow", pf6.L0(2131747636), R.drawable.msg_notifications, new ax1(eVar, (byte) 27));
        ox8Var31.h = "tg://settings/notifications/new-contacts";
        final byte b6 = 28;
        ox8 ox8Var32 = new ox8(9, pf6.L0(2131746942), "pinnedMessageRow", pf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b6;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var32.h = "tg://settings/notifications/pinned-messages";
        ox8 ox8Var33 = new ox8(10, pf6.L0(2131745826), "resetNotificationsRow", pf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var33.h = "tg://settings/notifications/reset";
        ox8 ox8Var34 = new ox8(11, pf6.L0(2131747590), "notificationsServiceRow", pf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8 ox8Var35 = new ox8(12, pf6.L0(2131747589), "notificationsServiceConnectionRow", pf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b7;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8 ox8Var36 = new ox8(13, pf6.L0(2131745989), "repeatRow", pf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b8;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8 ox8Var37 = new ox8(100, pf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b9;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var37.h = "tg://settings/privacy";
        final byte b10 = 25;
        ox8 ox8Var38 = new ox8(es7.t1, pf6.L0(2131743579), pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b10;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var38.h = "tg://settings/privacy/2sv";
        final byte b11 = 0;
        ox8 ox8Var39 = new ox8(es7.H1, pf6.L0(2131753835), pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b12) {
                    case 0:
                        if (ygc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new t70());
                            break;
                        }
                        break;
                    default:
                        if (!ygc.h(i).p()) {
                            b41 b0 = b41.b0(eVar2);
                            b0.getClass();
                            a31 a31Var = new a31(b0.X(), null);
                            byte b13 = 0;
                            a31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = pf6.M0(2131746471, null);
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
        ox8Var39.h = "tg://settings/privacy/auto-delete";
        final byte b12 = 26;
        ox8 ox8Var40 = new ox8(es7.s1, pf6.L0(2131747371), pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var40.h = "tg://settings/privacy/passcode";
        ox8 ox8Var41 = null;
        if (mka.h1) {
            ox8Var = ox8Var38;
            final byte b13 = 29;
            ox8Var2 = new ox8(es7.I1, pf6.L0(2131751159), "emailLoginRow", pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b13;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b22) {
                        case 0:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(28700);
                            oc6Var.a0(8200);
                            break;
                        case 1:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.b0(28700);
                            oc6Var2.a0(4112);
                            break;
                        case 2:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.a0(360928);
                            break;
                        case 3:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(360928);
                            oc6Var4.a0(32);
                            break;
                        case 4:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.b0(360928);
                            oc6Var5.a0(64);
                            break;
                        case 5:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(360928);
                            oc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oc6 oc6Var7 = new oc6();
                            eVar2.presentFragment(oc6Var7);
                            oc6Var7.b0(360928);
                            oc6Var7.a0(256);
                            break;
                        case 8:
                            oc6 oc6Var8 = new oc6();
                            eVar2.presentFragment(oc6Var8);
                            oc6Var8.b0(360928);
                            oc6Var8.a0(32768);
                            break;
                        case 9:
                            oc6 oc6Var9 = new oc6();
                            eVar2.presentFragment(oc6Var9);
                            oc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oc6 oc6Var10 = new oc6();
                            eVar2.presentFragment(oc6Var10);
                            oc6Var10.a0(1024);
                            break;
                        case 12:
                            oc6 oc6Var11 = new oc6();
                            eVar2.presentFragment(oc6Var11);
                            oc6Var11.a0(2048);
                            break;
                        case 13:
                            oc6 oc6Var12 = new oc6();
                            eVar2.presentFragment(oc6Var12);
                            while (true) {
                                ArrayList arrayList = oc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ic6) arrayList.get(i)).f) {
                                    oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                            dq8 dq8Var = new dq8(eVar2, 0, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                            dq8 dq8Var2 = new dq8(eVar2, 11, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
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
            ox8Var2.h = "tg://settings/privacy/login-email";
        } else {
            ox8Var = ox8Var38;
            ox8Var2 = null;
        }
        final byte b14 = 0;
        ox8 ox8Var42 = new ox8(101, pf6.L0(2131753666), pf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var42.h = "tg://settings/privacy/blocked";
        final byte b15 = 1;
        ox8 ox8Var43 = new ox8(es7.u1, pf6.L0(2131745266), R.drawable.msg2_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var43.h = "tg://settings/devices";
        final byte b16 = 2;
        ox8 ox8Var44 = new ox8(es7.p1, pf6.L0(2131746506), pf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var44.h = "tg://settings/privacy/phone-number/";
        final byte b17 = 3;
        ox8 ox8Var45 = new ox8(es7.m1, pf6.L0(2131746531), pf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b17;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var45.h = "tg://settings/privacy/last-seen";
        final byte b18 = 4;
        ox8 ox8Var46 = new ox8(es7.n1, pf6.L0(2131746493), pf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var46.h = "tg://settings/privacy/profile-photos";
        final byte b19 = 5;
        ox8 ox8Var47 = new ox8(es7.o1, pf6.L0(2131746553), pf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b19;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var47.h = "tg://settings/privacy/forwards";
        final byte b20 = 6;
        ox8 ox8Var48 = new ox8(es7.F1, pf6.L0(2131746516), pf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var48.h = "tg://settings/privacy/calls/p2p";
        final byte b21 = 7;
        ox8 ox8Var49 = new ox8(es7.q1, pf6.L0(2131752569), pf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var49.h = "tg://settings/privacy/calls";
        final byte b22 = 9;
        ox8 ox8Var50 = new ox8(es7.r1, pf6.L0(2131746533), pf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var50.h = "tg://settings/privacy/invites";
        final byte b23 = 1;
        ox8 ox8Var51 = new ox8(es7.G1, pf6.L0(2131746474), pf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b23;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b122) {
                    case 0:
                        if (ygc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new t70());
                            break;
                        }
                        break;
                    default:
                        if (!ygc.h(i).p()) {
                            b41 b0 = b41.b0(eVar2);
                            b0.getClass();
                            a31 a31Var = new a31(b0.X(), null);
                            byte b132 = 0;
                            a31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = pf6.M0(2131746471, null);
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
        ox8Var51.h = "tg://settings/privacy/voice";
        if (zg7.s1(currentAccount).l4.U0.f()) {
            ox8Var3 = ox8Var51;
            final byte b24 = 11;
            ox8Var4 = new ox8(121, pf6.L0(2131754156), "newChatsRow", pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: mx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b24;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b32) {
                        case 0:
                            dt8 dt8Var = new dt8();
                            dt8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(dt8Var);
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
                            dq8 dq8Var = new dq8(eVar2, 1, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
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
                            dq8 dq8Var2 = new dq8(eVar2, 2, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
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
                            dq8 dq8Var3 = new dq8(eVar2, 8, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (ygc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new sl6(i));
                    }
                }
            });
            ox8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            ox8Var3 = ox8Var51;
            ox8Var4 = null;
        }
        final byte b25 = 12;
        ox8 ox8Var52 = new ox8(es7.w1, pf6.L0(2131751553), "deleteAccountRow", pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var52.h = "tg://settings/privacy/self-destruct";
        final byte b26 = 13;
        ox8 ox8Var53 = new ox8(es7.x1, pf6.L0(2131746513), "paymentsClearRow", pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var53.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b27 = 14;
        ox8 ox8Var54 = new ox8(es7.y1, pf6.L0(2131742455), pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var54.h = "tg://settings/privacy/active-websites";
        final byte b28 = 15;
        ox8 ox8Var55 = new ox8(es7.z1, pf6.L0(2131743935), "contactsDeleteRow", pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var55.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b29 = 16;
        ox8 ox8Var56 = new ox8(es7.A1, pf6.L0(2131743937), "contactsSyncRow", pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b29;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var56.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b30 = 17;
        ox8 ox8Var57 = new ox8(es7.B1, pf6.L0(2131744051), "contactsSuggestRow", pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b30;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var57.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b31 = 19;
        ox8 ox8Var58 = new ox8(es7.C1, pf6.L0(2131748432), "secretMapRow", pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var58.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b32 = 20;
        ox8 ox8Var59 = new ox8(es7.D1, pf6.L0(2131745399), "secretWebpageRow", pf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var59.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b33 = 22;
        ox8 ox8Var60 = new ox8(es7.E1, pf6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var60.h = "tg://settings/devices";
        final byte b34 = 23;
        ox8 ox8Var61 = new ox8(121, pf6.L0(2131743847), "terminateAllSessionsRow", pf6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var61.h = "tg://settings/devices/terminate-sessions";
        final byte b35 = 24;
        ox8 ox8Var62 = new ox8(es7.F1, pf6.L0(2131748660), pf6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var62.h = "tg://settings/devices/link-desktop";
        final byte b36 = 25;
        ox8 ox8Var63 = new ox8(es7.d3, pf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var63.h = "tg://settings/privacy/data-settings";
        final byte b37 = 26;
        ox8 ox8Var64 = new ox8(es7.e3, pf6.L0(2131751633), "usageSectionRow", pf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        final byte b38 = 27;
        ox8 ox8Var65 = new ox8(es7.f3, pf6.L0(2131744459), pf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8Var65.h = "tg://settings/data/storage";
        final byte b39 = 28;
        ox8 ox8Var66 = new ox8(203, pf6.L0(2131748806), "keepMediaRow", pf6.L0(2131751634), pf6.L0(2131744459), R.drawable.msg2_data, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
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
                        dq8 dq8Var = new dq8(eVar2, 1, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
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
                        dq8 dq8Var2 = new dq8(eVar2, 2, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
                        dq8 dq8Var3 = new dq8(eVar2, 8, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new sl6(i));
                }
            }
        });
        ox8 ox8Var67 = new ox8(es7.h3, pf6.L0(2131752032), "cacheRow", pf6.L0(2131751634), pf6.L0(2131744459), R.drawable.msg2_data, new nx8(eVar, (byte) 0));
        ox8 ox8Var68 = new ox8(es7.i3, pf6.L0(2131748517), "databaseRow", pf6.L0(2131751634), pf6.L0(2131744459), R.drawable.msg2_data, new nx8(eVar, (byte) 1));
        ox8 ox8Var69 = new ox8(es7.j3, pf6.L0(2131748041), pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 2));
        ox8Var69.h = "tg://settings/data/usage";
        ox8 ox8Var70 = new ox8(es7.k3, pf6.L0(2131753752), "mediaDownloadSectionRow", pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 4));
        ox8 ox8Var71 = new ox8(es7.l3, pf6.L0(2131742428), pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 5));
        ox8 ox8Var72 = new ox8(es7.m3, pf6.L0(2131742430), pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 6));
        ox8 ox8Var73 = new ox8(210, pf6.L0(2131742429), pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 7));
        ox8 ox8Var74 = new ox8(es7.n3, pf6.L0(2131745825), "resetDownloadRow", pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 8));
        ox8Var74.h = "tg://settings/data/auto-download/reset";
        ox8 ox8Var75 = new ox8(es7.r3, pf6.L0(2131744077), "streamSectionRow", pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 9));
        ox8 ox8Var76 = new ox8(es7.s3, pf6.L0(2131751101), "enableStreamRow", pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 11));
        ox8 ox8Var77 = new ox8(es7.t3, pf6.L0(2131752569), "callsSectionRow", pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 12));
        ox8 ox8Var78 = new ox8(es7.u3, pf6.L0(2131742867), "useLessDataForCallsRow", pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 13));
        ox8Var78.h = "tg://settings/data/use-less-data";
        ox8 ox8Var79 = new ox8(es7.v3, pf6.L0(2131742896), "quickRepliesRow", pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 14));
        ox8 ox8Var80 = new ox8(es7.w3, pf6.L0(2131746315), pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 16));
        ox8Var80.h = "tg://settings/data/proxy";
        ox8 ox8Var81 = new ox8(es7.v1, pf6.L0(2131746557), "clearDraftsRow", pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 17));
        ox8Var81.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        ox8 ox8Var82 = new ox8(es7.y3, pf6.L0(2131745644), "saveToGallerySectionRow", pf6.L0(2131751634), R.drawable.msg2_data, new nx8(eVar, (byte) 18));
        ox8 ox8Var83 = new ox8(es7.z3, pf6.L0(2131745634), "saveToGalleryPeerRow", pf6.L0(2131751634), pf6.L0(2131745644), R.drawable.msg2_data, new nx8(eVar, (byte) 19));
        ox8Var83.h = "tg://settings/data/save-to-photos/chats";
        ox8 ox8Var84 = new ox8(es7.A3, pf6.L0(2131745641), "saveToGalleryGroupsRow", pf6.L0(2131751634), pf6.L0(2131745644), R.drawable.msg2_data, new nx8(eVar, (byte) 20));
        ox8Var84.h = "tg://settings/data/save-to-photos/groups";
        ox8 ox8Var85 = new ox8(es7.B3, pf6.L0(2131745643), "saveToGalleryChannelsRow", pf6.L0(2131751634), pf6.L0(2131745644), R.drawable.msg2_data, new ax1(eVar, (byte) 6));
        ox8Var85.h = "tg://settings/data/save-to-photos/channels";
        ox8 ox8Var86 = new ox8(es7.W4, pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 7));
        ox8Var86.h = "tg://settings/appearance/themes";
        ox8 ox8Var87 = new ox8(es7.X4, pf6.L0(2131743830), "textSizeHeaderRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 8));
        ox8Var87.h = "tg://settings/appearance/text-size";
        ox8 ox8Var88 = new ox8(es7.Y4, pf6.L0(2131752523), pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 9));
        ox8Var88.h = "tg://settings/appearance/wallpapers";
        ox8 ox8Var89 = new ox8(es7.Z4, pf6.L0(2131745253), null, pf6.L0(2131752167), pf6.L0(2131752201), R.drawable.msg2_discussion, new ax1(eVar, (byte) 10));
        ox8 ox8Var90 = new ox8(es7.a5, pf6.L0(2131745822), "resetRow", pf6.L0(2131752167), pf6.L0(2131752201), R.drawable.msg2_discussion, new ax1(eVar, (byte) 12));
        ox8 ox8Var91 = new ox8(es7.c5, pf6.L0(2131751968), "themeHeaderRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 13));
        ox8 ox8Var92 = new ox8(es7.p5, pf6.L0(2131752851), null, pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 14));
        ox8 ox8Var93 = new ox8(es7.q5, pf6.L0(2131751669), "createNewThemeRow", pf6.L0(2131752167), pf6.L0(2131752851), R.drawable.msg2_discussion, new ax1(eVar, (byte) 15));
        ox8Var93.h = "tg://settings/appearance/themes/create";
        ox8 ox8Var94 = new ox8(es7.r5, pf6.L0(2131752813), "bubbleRadiusHeaderRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 17));
        ox8Var94.h = "tg://settings/appearance/message-corners";
        ox8 ox8Var95 = new ox8(es7.s5, pf6.L0(2131752182), "chatListHeaderRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 18));
        ox8 ox8Var96 = new ox8(es7.t5, pf6.L0(2131752179), "swipeGestureHeaderRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 19));
        ox8 ox8Var97 = new ox8(es7.u5, pf6.L0(2131754225), "appIconHeaderRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 20));
        ox8Var97.h = "tg://settings/appearance/app-icon";
        ox8 ox8Var98 = new ox8(es7.b5, pf6.L0(2131753769), pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 21));
        ox8 ox8Var99 = new ox8(es7.y5, pf6.L0(2131747967), "nextMediaTapRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 22));
        ox8Var99.h = "tg://settings/appearance/tap-for-next-media";
        ox8 ox8Var100 = new ox8(es7.x5, pf6.L0(2131746141), "raiseToListenRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 24));
        ox8Var100.h = "tg://settings/data/raise-to-listen";
        ox8 ox8Var101 = new ox8(es7.g5, pf6.L0(2131746139), "raiseToSpeakRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 25));
        ox8Var101.h = "tg://settings/data/raise-to-speak";
        ox8 ox8Var102 = new ox8(es7.w5, pf6.L0(2131747146), "pauseOnMediaRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 26));
        ox8Var102.h = "tg://settings/data/pause-music";
        ox8 ox8Var103 = new ox8(es7.v5, pf6.L0(2131748182), "bluetoothScoRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 28));
        ox8 ox8Var104 = new ox8(es7.e5, pf6.L0(2131751395), "directShareRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 29));
        final byte b40 = 0;
        ox8 ox8Var105 = new ox8(es7.h5, pf6.L0(2131745347), "sendByEnterRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b40;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b41 = 1;
        ox8 ox8Var106 = new ox8(es7.o5, pf6.L0(2131751324), "distanceRow", pf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b41;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b42 = 2;
        ox8 ox8Var107 = new ox8(600, pf6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b42;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var107.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b43 = 3;
        ox8 ox8Var108 = new ox8(601, pf6.L0(2131744041), "suggestRow", pf6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b43;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b44 = 4;
        ox8 ox8Var109 = new ox8(602, pf6.L0(2131750790), "featuredStickersHeaderRow", pf6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b44;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b45 = 6;
        ox8 ox8Var110 = new ox8(603, pf6.L0(2131748422), null, pf6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b45;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b46 = 7;
        ox8 ox8Var111 = new ox8(604, pf6.L0(2131754113), null, pf6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b46;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var111.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b47 = 9;
        ox8 ox8Var112 = new ox8(605, pf6.L0(2131754118), null, pf6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b47;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b48 = 10;
        ox8 ox8Var113 = new ox8(606, pf6.L0(2131748777), "largeEmojiRow", pf6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b48;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var113.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b49 = 11;
        ox8 ox8Var114 = new ox8(607, pf6.L0(2131748465), null, pf6.L0(2131746782), pf6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b49;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b50 = 12;
        ox8 ox8Var115 = new ox8(608, pf6.L0(2131751153), null, pf6.L0(2131744500), R.drawable.input_smile, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b50;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var115.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b51 = 13;
        ox8 ox8Var116 = new ox8(609, pf6.L0(2131744055), "suggestAnimatedEmojiRow", pf6.L0(2131744500), pf6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b51;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b52 = 14;
        ox8 ox8Var117 = new ox8(610, pf6.L0(2131750792), "featuredStickersHeaderRow", pf6.L0(2131744500), pf6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b52;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b53 = 15;
        ox8 ox8Var118 = new ox8(611, pf6.L0(2131751307), null, pf6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b53;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        final byte b54 = 16;
        ox8 ox8Var119 = new ox8(700, pf6.L0(2131750648), null, R.drawable.msg2_folder, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b54;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var119.h = "tg://settings/folders";
        final byte b55 = 25;
        ox8 ox8Var120 = new ox8(701, pf6.L0(2131751673), "createFilterRow", pf6.L0(2131750648), R.drawable.msg2_folder, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b55;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var120.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            ox8Var5 = ox8Var120;
            ox8Var6 = ox8Var111;
            ox8Var7 = ox8Var113;
            final byte b56 = 6;
            ox8Var8 = ox8Var115;
            ox8Var9 = new ox8(800, pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b56;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(28700);
                            oc6Var.a0(8200);
                            break;
                        case 1:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.b0(28700);
                            oc6Var2.a0(4112);
                            break;
                        case 2:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.a0(360928);
                            break;
                        case 3:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(360928);
                            oc6Var4.a0(32);
                            break;
                        case 4:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.b0(360928);
                            oc6Var5.a0(64);
                            break;
                        case 5:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(360928);
                            oc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oc6 oc6Var7 = new oc6();
                            eVar2.presentFragment(oc6Var7);
                            oc6Var7.b0(360928);
                            oc6Var7.a0(256);
                            break;
                        case 8:
                            oc6 oc6Var8 = new oc6();
                            eVar2.presentFragment(oc6Var8);
                            oc6Var8.b0(360928);
                            oc6Var8.a0(32768);
                            break;
                        case 9:
                            oc6 oc6Var9 = new oc6();
                            eVar2.presentFragment(oc6Var9);
                            oc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oc6 oc6Var10 = new oc6();
                            eVar2.presentFragment(oc6Var10);
                            oc6Var10.a0(1024);
                            break;
                        case 12:
                            oc6 oc6Var11 = new oc6();
                            eVar2.presentFragment(oc6Var11);
                            oc6Var11.a0(2048);
                            break;
                        case 13:
                            oc6 oc6Var12 = new oc6();
                            eVar2.presentFragment(oc6Var12);
                            while (true) {
                                ArrayList arrayList = oc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ic6) arrayList.get(i)).f) {
                                    oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                            dq8 dq8Var = new dq8(eVar2, 0, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                            dq8 dq8Var2 = new dq8(eVar2, 11, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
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
            ox8Var5 = ox8Var120;
            ox8Var6 = ox8Var111;
            ox8Var7 = ox8Var113;
            ox8Var8 = ox8Var115;
            ox8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b57 = 17;
            ox8Var10 = new ox8(801, pf6.L0(2131746714), pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b57;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(28700);
                            oc6Var.a0(8200);
                            break;
                        case 1:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.b0(28700);
                            oc6Var2.a0(4112);
                            break;
                        case 2:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.a0(360928);
                            break;
                        case 3:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(360928);
                            oc6Var4.a0(32);
                            break;
                        case 4:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.b0(360928);
                            oc6Var5.a0(64);
                            break;
                        case 5:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(360928);
                            oc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oc6 oc6Var7 = new oc6();
                            eVar2.presentFragment(oc6Var7);
                            oc6Var7.b0(360928);
                            oc6Var7.a0(256);
                            break;
                        case 8:
                            oc6 oc6Var8 = new oc6();
                            eVar2.presentFragment(oc6Var8);
                            oc6Var8.b0(360928);
                            oc6Var8.a0(32768);
                            break;
                        case 9:
                            oc6 oc6Var9 = new oc6();
                            eVar2.presentFragment(oc6Var9);
                            oc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oc6 oc6Var10 = new oc6();
                            eVar2.presentFragment(oc6Var10);
                            oc6Var10.a0(1024);
                            break;
                        case 12:
                            oc6 oc6Var11 = new oc6();
                            eVar2.presentFragment(oc6Var11);
                            oc6Var11.a0(2048);
                            break;
                        case 13:
                            oc6 oc6Var12 = new oc6();
                            eVar2.presentFragment(oc6Var12);
                            while (true) {
                                ArrayList arrayList = oc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ic6) arrayList.get(i)).f) {
                                    oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                            dq8 dq8Var = new dq8(eVar2, 0, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                            dq8 dq8Var2 = new dq8(eVar2, 11, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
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
            ox8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b58 = 27;
            ox8Var11 = new ox8(802, pf6.L0(2131746723), pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b58;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(28700);
                            oc6Var.a0(8200);
                            break;
                        case 1:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.b0(28700);
                            oc6Var2.a0(4112);
                            break;
                        case 2:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.a0(360928);
                            break;
                        case 3:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(360928);
                            oc6Var4.a0(32);
                            break;
                        case 4:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.b0(360928);
                            oc6Var5.a0(64);
                            break;
                        case 5:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(360928);
                            oc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oc6 oc6Var7 = new oc6();
                            eVar2.presentFragment(oc6Var7);
                            oc6Var7.b0(360928);
                            oc6Var7.a0(256);
                            break;
                        case 8:
                            oc6 oc6Var8 = new oc6();
                            eVar2.presentFragment(oc6Var8);
                            oc6Var8.b0(360928);
                            oc6Var8.a0(32768);
                            break;
                        case 9:
                            oc6 oc6Var9 = new oc6();
                            eVar2.presentFragment(oc6Var9);
                            oc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oc6 oc6Var10 = new oc6();
                            eVar2.presentFragment(oc6Var10);
                            oc6Var10.a0(1024);
                            break;
                        case 12:
                            oc6 oc6Var11 = new oc6();
                            eVar2.presentFragment(oc6Var11);
                            oc6Var11.a0(2048);
                            break;
                        case 13:
                            oc6 oc6Var12 = new oc6();
                            eVar2.presentFragment(oc6Var12);
                            while (true) {
                                ArrayList arrayList = oc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ic6) arrayList.get(i)).f) {
                                    oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                            dq8 dq8Var = new dq8(eVar2, 0, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                            dq8 dq8Var2 = new dq8(eVar2, 11, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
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
            ox8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            final byte b59 = 8;
            ox8Var12 = new ox8(803, pf6.L0(2131746680), pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: mx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b59;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            dt8 dt8Var = new dt8();
                            dt8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(dt8Var);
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
                            dq8 dq8Var = new dq8(eVar2, 1, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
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
                            dq8 dq8Var2 = new dq8(eVar2, 2, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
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
                            dq8 dq8Var3 = new dq8(eVar2, 8, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (ygc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new sl6(i));
                    }
                }
            });
        } else {
            ox8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            final byte b60 = 18;
            ox8Var13 = new ox8(804, pf6.L0(2131746728), pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: mx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b60;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            dt8 dt8Var = new dt8();
                            dt8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(dt8Var);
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
                            dq8 dq8Var = new dq8(eVar2, 1, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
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
                            dq8 dq8Var2 = new dq8(eVar2, 2, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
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
                            dq8 dq8Var3 = new dq8(eVar2, 8, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (ygc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new sl6(i));
                    }
                }
            });
        } else {
            ox8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b61 = 29;
            ox8Var14 = new ox8(805, pf6.L0(2131746678), pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: mx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b61;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            dt8 dt8Var = new dt8();
                            dt8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(dt8Var);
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
                            dq8 dq8Var = new dq8(eVar2, 1, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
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
                            dq8 dq8Var2 = new dq8(eVar2, 2, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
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
                            dq8 dq8Var3 = new dq8(eVar2, 8, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (ygc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new sl6(i));
                    }
                }
            });
        } else {
            ox8Var14 = null;
        }
        ox8 ox8Var121 = F(currentAccount, 3) ? new ox8(806, pf6.L0(2131746708), pf6.L0(2131743870), R.drawable.msg_settings_premium, new nx8(eVar, (byte) 10)) : null;
        ox8 ox8Var122 = F(currentAccount, 4) ? new ox8(807, pf6.L0(2131746699), pf6.L0(2131743870), R.drawable.msg_settings_premium, new nx8(eVar, (byte) 21)) : null;
        ox8 ox8Var123 = F(currentAccount, 5) ? new ox8(808, pf6.L0(2131746692), pf6.L0(2131743870), R.drawable.msg_settings_premium, new ax1(eVar, (byte) 16)) : null;
        if (F(currentAccount, 9)) {
            final byte b62 = 8;
            ox8Var15 = new ox8(809, pf6.L0(2131746741), pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b62;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            dn9.o(0, eVar2);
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
                            dq8 dq8Var = new dq8(eVar2, 9, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(3);
                            oc6Var.a0(2);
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
                            eVar2.presentFragment(new w99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            dq8 dq8Var2 = new dq8(eVar2, 6, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 19:
                            dq8 dq8Var3 = new dq8(eVar2, 7, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 20:
                            dq8 dq8Var4 = new dq8(eVar2, 10, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 21:
                            dq8 dq8Var5 = new dq8(eVar2, 12, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new oc6());
                            break;
                        case 23:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.a0(3);
                            break;
                        case 24:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.b0(3);
                            oc6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(3);
                            oc6Var4.a0(2);
                            break;
                        case 27:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(28700);
                            oc6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            ox8Var15 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b63 = 18;
            ox8Var16 = new ox8(810, pf6.L0(2131746703), pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b63;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            dn9.o(0, eVar2);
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
                            dq8 dq8Var = new dq8(eVar2, 9, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(3);
                            oc6Var.a0(2);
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
                            eVar2.presentFragment(new w99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            dq8 dq8Var2 = new dq8(eVar2, 6, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 19:
                            dq8 dq8Var3 = new dq8(eVar2, 7, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 20:
                            dq8 dq8Var4 = new dq8(eVar2, 10, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 21:
                            dq8 dq8Var5 = new dq8(eVar2, 12, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new oc6());
                            break;
                        case 23:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.a0(3);
                            break;
                        case 24:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.b0(3);
                            oc6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(3);
                            oc6Var4.a0(2);
                            break;
                        case 27:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(28700);
                            oc6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            ox8Var16 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b64 = 19;
            ox8Var17 = new ox8(811, pf6.L0(2131746738), pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b64;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            dn9.o(0, eVar2);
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
                            dq8 dq8Var = new dq8(eVar2, 9, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(3);
                            oc6Var.a0(2);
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
                            eVar2.presentFragment(new w99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            dq8 dq8Var2 = new dq8(eVar2, 6, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 19:
                            dq8 dq8Var3 = new dq8(eVar2, 7, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 20:
                            dq8 dq8Var4 = new dq8(eVar2, 10, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 21:
                            dq8 dq8Var5 = new dq8(eVar2, 12, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new oc6());
                            break;
                        case 23:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.a0(3);
                            break;
                        case 24:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.b0(3);
                            oc6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(3);
                            oc6Var4.a0(2);
                            break;
                        case 27:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(28700);
                            oc6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            ox8Var17 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b65 = 20;
            ox8Var18 = new ox8(812, pf6.L0(2131746736), pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b65;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            dn9.o(0, eVar2);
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
                            dq8 dq8Var = new dq8(eVar2, 9, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(3);
                            oc6Var.a0(2);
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
                            eVar2.presentFragment(new w99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            dq8 dq8Var2 = new dq8(eVar2, 6, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 19:
                            dq8 dq8Var3 = new dq8(eVar2, 7, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 20:
                            dq8 dq8Var4 = new dq8(eVar2, 10, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 21:
                            dq8 dq8Var5 = new dq8(eVar2, 12, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new oc6());
                            break;
                        case 23:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.a0(3);
                            break;
                        case 24:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.b0(3);
                            oc6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(3);
                            oc6Var4.a0(2);
                            break;
                        case 27:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(28700);
                            oc6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            ox8Var18 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b66 = 21;
            ox8Var19 = new ox8(813, pf6.L0(2131746720), pf6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b66;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            dn9.o(0, eVar2);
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
                            dq8 dq8Var = new dq8(eVar2, 9, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(3);
                            oc6Var.a0(2);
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
                            eVar2.presentFragment(new w99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            dq8 dq8Var2 = new dq8(eVar2, 6, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 19:
                            dq8 dq8Var3 = new dq8(eVar2, 7, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 20:
                            dq8 dq8Var4 = new dq8(eVar2, 10, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 21:
                            dq8 dq8Var5 = new dq8(eVar2, 12, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new oc6());
                            break;
                        case 23:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.a0(3);
                            break;
                        case 24:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.b0(3);
                            oc6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(3);
                            oc6Var4.a0(2);
                            break;
                        case 27:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(28700);
                            oc6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            ox8Var19 = null;
        }
        final byte b67 = 22;
        ox8 ox8Var124 = new ox8(900, pf6.L0(2131746782), null, R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b67;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var124.h = "tg://settings/power-saving";
        final byte b68 = 23;
        ox8 ox8Var125 = new ox8(901, pf6.L0(2131748593), pf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b68;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var125.h = "tg://settings/power-saving/stickers";
        final byte b69 = 24;
        ox8 ox8Var126 = new ox8(902, pf6.L0(2131748605), null, pf6.L0(2131746782), pf6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b69;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b70 = 26;
        ox8 ox8Var127 = new ox8(903, pf6.L0(2131748607), null, pf6.L0(2131746782), pf6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b70;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b71 = 27;
        ox8 ox8Var128 = new ox8(904, pf6.L0(2131748598), pf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b71;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        ox8Var128.h = "tg://settings/power-saving/emoji";
        final byte b72 = 29;
        ox8 ox8Var129 = new ox8(905, pf6.L0(2131748605), null, pf6.L0(2131746782), pf6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b72;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        dn9.o(0, eVar2);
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
                        dq8 dq8Var = new dq8(eVar2, 9, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(3);
                        oc6Var.a0(2);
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
                        eVar2.presentFragment(new w99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        dq8 dq8Var2 = new dq8(eVar2, 6, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 19:
                        dq8 dq8Var3 = new dq8(eVar2, 7, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 20:
                        dq8 dq8Var4 = new dq8(eVar2, 10, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 21:
                        dq8 dq8Var5 = new dq8(eVar2, 12, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oc6());
                        break;
                    case 23:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.a0(3);
                        break;
                    case 24:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.b0(3);
                        oc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(3);
                        oc6Var4.a0(2);
                        break;
                    case 27:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(28700);
                        oc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b73 = 0;
        ox8 ox8Var130 = new ox8(906, pf6.L0(2131748604), null, pf6.L0(2131746782), pf6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b73;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8 ox8Var131 = new ox8(907, pf6.L0(2131748607), null, pf6.L0(2131746782), pf6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b74;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8 ox8Var132 = new ox8(908, pf6.L0(2131748599), pf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b75;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var132.h = "tg://settings/power-saving/effects";
        final byte b76 = 3;
        ox8 ox8Var133 = new ox8(909, pf6.L0(2131748602), null, pf6.L0(2131746782), pf6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b76;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var133.h = "tg://settings/power-saving/background";
        final byte b77 = 4;
        ox8 ox8Var134 = new ox8(910, pf6.L0(2131748590), null, pf6.L0(2131746782), pf6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b77;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8 ox8Var135 = new ox8(911, pf6.L0(2131748594), null, pf6.L0(2131746782), pf6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b78;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        if (mka.o() >= 1) {
            final byte b79 = 7;
            ox8Var20 = new ox8(es7.w5, pf6.L0(2131748601), null, pf6.L0(2131746782), pf6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b79;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(28700);
                            oc6Var.a0(8200);
                            break;
                        case 1:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.b0(28700);
                            oc6Var2.a0(4112);
                            break;
                        case 2:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.a0(360928);
                            break;
                        case 3:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(360928);
                            oc6Var4.a0(32);
                            break;
                        case 4:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.b0(360928);
                            oc6Var5.a0(64);
                            break;
                        case 5:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(360928);
                            oc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oc6 oc6Var7 = new oc6();
                            eVar2.presentFragment(oc6Var7);
                            oc6Var7.b0(360928);
                            oc6Var7.a0(256);
                            break;
                        case 8:
                            oc6 oc6Var8 = new oc6();
                            eVar2.presentFragment(oc6Var8);
                            oc6Var8.b0(360928);
                            oc6Var8.a0(32768);
                            break;
                        case 9:
                            oc6 oc6Var9 = new oc6();
                            eVar2.presentFragment(oc6Var9);
                            oc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oc6 oc6Var10 = new oc6();
                            eVar2.presentFragment(oc6Var10);
                            oc6Var10.a0(1024);
                            break;
                        case 12:
                            oc6 oc6Var11 = new oc6();
                            eVar2.presentFragment(oc6Var11);
                            oc6Var11.a0(2048);
                            break;
                        case 13:
                            oc6 oc6Var12 = new oc6();
                            eVar2.presentFragment(oc6Var12);
                            while (true) {
                                ArrayList arrayList = oc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ic6) arrayList.get(i)).f) {
                                    oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                            dq8 dq8Var = new dq8(eVar2, 0, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                            dq8 dq8Var2 = new dq8(eVar2, 11, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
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
            ox8Var20 = null;
        }
        final byte b80 = 8;
        ox8 ox8Var136 = new ox8(912, pf6.L0(2131748595), null, pf6.L0(2131746782), pf6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b80;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8 ox8Var137 = new ox8(913, pf6.L0(2131748600), pf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var137.h = "tg://settings/power-saving/call-animations";
        final byte b82 = 11;
        ox8 ox8Var138 = new ox8(es7.q3, pf6.L0(2131748603), pf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var138.h = "tg://settings/power-saving/videos";
        final byte b83 = 12;
        ox8 ox8Var139 = new ox8(es7.p3, pf6.L0(2131748606), pf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var139.h = "tg://settings/power-saving/gifs";
        final byte b84 = 13;
        ox8 ox8Var140 = new ox8(914, pf6.L0(2131748589), pf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var140.h = "tg://settings/power-saving/transitions";
        final byte b85 = 14;
        ox8 ox8Var141 = new ox8(400, pf6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var141.h = "tg://settings/language";
        final byte b86 = 15;
        ox8 ox8Var142 = new ox8(405, pf6.L0(2131745042), pf6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b86;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var142.h = "tg://settings/language/show-button";
        if (zg7.s1(currentAccount).j4.r()) {
            final byte b87 = 16;
            ox8 ox8Var143 = new ox8(406, pf6.L0(2131751315), pf6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b87;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            oc6 oc6Var = new oc6();
                            eVar2.presentFragment(oc6Var);
                            oc6Var.b0(28700);
                            oc6Var.a0(8200);
                            break;
                        case 1:
                            oc6 oc6Var2 = new oc6();
                            eVar2.presentFragment(oc6Var2);
                            oc6Var2.b0(28700);
                            oc6Var2.a0(4112);
                            break;
                        case 2:
                            oc6 oc6Var3 = new oc6();
                            eVar2.presentFragment(oc6Var3);
                            oc6Var3.a0(360928);
                            break;
                        case 3:
                            oc6 oc6Var4 = new oc6();
                            eVar2.presentFragment(oc6Var4);
                            oc6Var4.b0(360928);
                            oc6Var4.a0(32);
                            break;
                        case 4:
                            oc6 oc6Var5 = new oc6();
                            eVar2.presentFragment(oc6Var5);
                            oc6Var5.b0(360928);
                            oc6Var5.a0(64);
                            break;
                        case 5:
                            oc6 oc6Var6 = new oc6();
                            eVar2.presentFragment(oc6Var6);
                            oc6Var6.b0(360928);
                            oc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oc6 oc6Var7 = new oc6();
                            eVar2.presentFragment(oc6Var7);
                            oc6Var7.b0(360928);
                            oc6Var7.a0(256);
                            break;
                        case 8:
                            oc6 oc6Var8 = new oc6();
                            eVar2.presentFragment(oc6Var8);
                            oc6Var8.b0(360928);
                            oc6Var8.a0(32768);
                            break;
                        case 9:
                            oc6 oc6Var9 = new oc6();
                            eVar2.presentFragment(oc6Var9);
                            oc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oc6 oc6Var10 = new oc6();
                            eVar2.presentFragment(oc6Var10);
                            oc6Var10.a0(1024);
                            break;
                        case 12:
                            oc6 oc6Var11 = new oc6();
                            eVar2.presentFragment(oc6Var11);
                            oc6Var11.a0(2048);
                            break;
                        case 13:
                            oc6 oc6Var12 = new oc6();
                            eVar2.presentFragment(oc6Var12);
                            while (true) {
                                ArrayList arrayList = oc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ic6) arrayList.get(i)).f) {
                                    oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                            dq8 dq8Var = new dq8(eVar2, 0, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                            dq8 dq8Var2 = new dq8(eVar2, 11, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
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
            ox8Var143.h = "tg://settings/language/do-not-translate";
            ox8Var41 = ox8Var143;
        }
        final byte b88 = 18;
        ox8 ox8Var144 = new ox8(402, pf6.L0(2131753971), pf6.L0(2131745194), R.drawable.msg2_help, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b88;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var144.h = "tg://settings/ask-question";
        final byte b89 = 19;
        ox8 ox8Var145 = new ox8(403, pf6.L0(2131743881), pf6.L0(2131745194), R.drawable.msg2_help, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b89;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var145.h = "tg://settings/faq";
        final byte b90 = 20;
        ox8 ox8Var146 = new ox8(404, pf6.L0(2131746499), pf6.L0(2131745194), R.drawable.msg2_help, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b90;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oc6 oc6Var = new oc6();
                        eVar2.presentFragment(oc6Var);
                        oc6Var.b0(28700);
                        oc6Var.a0(8200);
                        break;
                    case 1:
                        oc6 oc6Var2 = new oc6();
                        eVar2.presentFragment(oc6Var2);
                        oc6Var2.b0(28700);
                        oc6Var2.a0(4112);
                        break;
                    case 2:
                        oc6 oc6Var3 = new oc6();
                        eVar2.presentFragment(oc6Var3);
                        oc6Var3.a0(360928);
                        break;
                    case 3:
                        oc6 oc6Var4 = new oc6();
                        eVar2.presentFragment(oc6Var4);
                        oc6Var4.b0(360928);
                        oc6Var4.a0(32);
                        break;
                    case 4:
                        oc6 oc6Var5 = new oc6();
                        eVar2.presentFragment(oc6Var5);
                        oc6Var5.b0(360928);
                        oc6Var5.a0(64);
                        break;
                    case 5:
                        oc6 oc6Var6 = new oc6();
                        eVar2.presentFragment(oc6Var6);
                        oc6Var6.b0(360928);
                        oc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oc6 oc6Var7 = new oc6();
                        eVar2.presentFragment(oc6Var7);
                        oc6Var7.b0(360928);
                        oc6Var7.a0(256);
                        break;
                    case 8:
                        oc6 oc6Var8 = new oc6();
                        eVar2.presentFragment(oc6Var8);
                        oc6Var8.b0(360928);
                        oc6Var8.a0(32768);
                        break;
                    case 9:
                        oc6 oc6Var9 = new oc6();
                        eVar2.presentFragment(oc6Var9);
                        oc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oc6 oc6Var10 = new oc6();
                        eVar2.presentFragment(oc6Var10);
                        oc6Var10.a0(1024);
                        break;
                    case 12:
                        oc6 oc6Var11 = new oc6();
                        eVar2.presentFragment(oc6Var11);
                        oc6Var11.a0(2048);
                        break;
                    case 13:
                        oc6 oc6Var12 = new oc6();
                        eVar2.presentFragment(oc6Var12);
                        while (true) {
                            ArrayList arrayList = oc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ic6) arrayList.get(i)).f) {
                                oc6Var12.b.j1(new dh(oc6Var12, i, (byte) 11));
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
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), pf6.M0(2131746497, null));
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
                        dq8 dq8Var2 = new dq8(eVar2, 11, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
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
        ox8Var146.h = "tg://settings/privacy-policy";
        return new ox8[]{ox8Var21, ox8Var22, ox8Var23, ox8Var24, ox8Var25, ox8Var26, ox8Var27, ox8Var28, ox8Var29, ox8Var30, ox8Var31, ox8Var32, ox8Var33, ox8Var34, ox8Var35, ox8Var36, ox8Var37, ox8Var, ox8Var39, ox8Var40, ox8Var2, ox8Var42, ox8Var43, ox8Var44, ox8Var45, ox8Var46, ox8Var47, ox8Var48, ox8Var49, ox8Var50, ox8Var3, ox8Var4, ox8Var52, ox8Var53, ox8Var54, ox8Var55, ox8Var56, ox8Var57, ox8Var58, ox8Var59, ox8Var60, ox8Var61, ox8Var62, ox8Var63, ox8Var64, ox8Var65, ox8Var66, ox8Var67, ox8Var68, ox8Var69, ox8Var70, ox8Var71, ox8Var72, ox8Var73, ox8Var74, ox8Var75, ox8Var76, ox8Var77, ox8Var78, ox8Var79, ox8Var80, ox8Var81, ox8Var82, ox8Var83, ox8Var84, ox8Var85, ox8Var86, ox8Var87, ox8Var88, ox8Var89, ox8Var90, ox8Var91, ox8Var92, ox8Var93, ox8Var94, ox8Var95, ox8Var96, ox8Var97, ox8Var98, ox8Var99, ox8Var100, ox8Var101, ox8Var102, ox8Var103, ox8Var104, ox8Var105, ox8Var106, ox8Var107, ox8Var108, ox8Var109, ox8Var110, ox8Var6, ox8Var112, ox8Var7, ox8Var114, ox8Var8, ox8Var116, ox8Var117, ox8Var118, ox8Var119, ox8Var5, ox8Var9, ox8Var10, ox8Var11, ox8Var12, ox8Var13, ox8Var14, ox8Var121, ox8Var122, ox8Var123, ox8Var15, ox8Var16, ox8Var17, ox8Var18, ox8Var19, ox8Var124, ox8Var125, ox8Var126, ox8Var127, ox8Var128, ox8Var129, ox8Var130, ox8Var131, ox8Var132, ox8Var133, ox8Var134, ox8Var135, ox8Var20, ox8Var136, ox8Var137, ox8Var138, ox8Var139, ox8Var140, ox8Var141, ox8Var142, ox8Var41, ox8Var144, ox8Var145, ox8Var146};
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 0;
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
            jg4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof ox8) {
                ((ox8) obj2).g = i;
            } else if (obj2 instanceof mg7) {
                ((mg7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        zg7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = zg7.s1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(zg7.s1(i).i2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = pf6.M0(2131743879, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new g55(this, (byte) 22));
    }

    public final void I(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            uq3 uq3Var = Utilities.g;
            ns8 ns8Var = new ns8(this, str, (byte) 20);
            this.y = ns8Var;
            uq3Var.d(ns8Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(pf6.M0(2131745192, null));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        f();
    }

    public final void J() {
        String[] strArr;
        ox8 ox8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            ox8[] ox8VarArr = this.c;
            if (i >= ox8VarArr.length) {
                break;
            }
            ox8 ox8Var2 = ox8VarArr[i];
            if (ox8Var2 != null) {
                hashMap.put(Integer.valueOf(ox8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = zg7.e1().getStringSet("settingsSearchRecent2", null);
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
                        mg7 mg7Var = new mg7(readString, strArr, serializedData.readString(false));
                        mg7Var.d = readInt32;
                        arrayList.add(mg7Var);
                    } else if (readInt322 == 1 && (ox8Var = (ox8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        ox8Var.g = readInt32;
                        arrayList.add(ox8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new pq7(this, (byte) 10));
    }

    @Override // sc9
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

    @Override // sc9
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

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((h95) view).setText(pf6.M0(2131745197, null));
                return;
            } else {
                if (i2 == 2) {
                    ((gj5) view).setText(pf6.M0(2131745184, null));
                    return;
                }
                return;
            }
        }
        rha rhaVar = (rha) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int k = wt2.k(1, i, arrayList);
                rhaVar.a((CharSequence) this.n.get(this.r.size() + k), ((mg7) this.s.get(k)).b, true, k < this.r.size() - 1);
                return;
            } else {
                ox8 ox8Var = (ox8) arrayList.get(i);
                ox8 ox8Var2 = i > 0 ? (ox8) this.r.get(i - 1) : null;
                rhaVar.b((CharSequence) this.n.get(i), ox8Var.d, (ox8Var2 == null || ox8Var2.e != ox8Var.e) ? ox8Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int k2 = wt2.k(1, i, arrayList2);
            mg7 mg7Var = (mg7) this.d.get(k2);
            rhaVar.a(mg7Var.a, mg7Var.b, true, k2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof ox8) {
            ox8 ox8Var3 = (ox8) obj;
            rhaVar.a(ox8Var3.a, ox8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof mg7) {
            mg7 mg7Var2 = (mg7) obj;
            rhaVar.a(mg7Var2.a, mg7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View gj5Var = i != 0 ? i != 1 ? new gj5(context, 16) : new h95(context, null) : new rha(context);
        gj5Var.setLayoutParams(new bd9(-1, -2));
        return new wb9(gj5Var);
    }
}
