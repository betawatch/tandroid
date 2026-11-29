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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class uu8 extends t99 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public tu8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public lr8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public uu8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (!ye7.t1(i).N3() || aec.h(i).p()) {
            return i2 == -1 || ye7.t1(i).E0.get(i2, -1) != -1;
        }
        return false;
    }

    public static tu8[] H(final e eVar) {
        tu8 tu8Var;
        tu8 tu8Var2;
        tu8 tu8Var3;
        tu8 tu8Var4;
        tu8 tu8Var5;
        tu8 tu8Var6;
        tu8 tu8Var7;
        tu8 tu8Var8;
        tu8 tu8Var9;
        tu8 tu8Var10;
        tu8 tu8Var11;
        tu8 tu8Var12;
        tu8 tu8Var13;
        tu8 tu8Var14;
        tu8 tu8Var15;
        tu8 tu8Var16;
        tu8 tu8Var17;
        tu8 tu8Var18;
        tu8 tu8Var19;
        tu8 tu8Var20;
        final int currentAccount = eVar.getCurrentAccount();
        tu8 tu8Var21 = new tu8(500, nd6.L0(2131751197), 0, new lr8(eVar, eVar.getResourceProvider(), (byte) 14));
        final byte b = 28;
        tu8 tu8Var22 = new tu8(501, nd6.L0(2131752486), 0, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                e eVar2 = eVar;
                switch (b2) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var22.h = "tg://settings/edit/change-number";
        final byte b2 = 10;
        tu8 tu8Var23 = new tu8(502, nd6.L0(2131754461), 0, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b3) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var23.h = "tg://settings/edit/add-account";
        final byte b3 = 21;
        tu8 tu8Var24 = new tu8(1, nd6.L0(2131747617), R.drawable.msg_notifications, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var24.h = "tg://settings/notifications";
        tu8 tu8Var25 = new tu8(2, nd6.L0(2131747573), nd6.L0(2131747617), R.drawable.msg_notifications, new su8(eVar, (byte) 3));
        tu8Var25.h = "tg://settings/notifications/private-chats";
        tu8 tu8Var26 = new tu8(3, nd6.L0(2131747602), nd6.L0(2131747617), R.drawable.msg_notifications, new su8(eVar, (byte) 15));
        tu8Var26.h = "tg://settings/notifications/groups";
        tu8 tu8Var27 = new tu8(4, nd6.L0(2131747616), nd6.L0(2131747617), R.drawable.msg_notifications, new bx1(eVar, (byte) 11));
        tu8Var27.h = "tg://settings/notifications/channels";
        tu8 tu8Var28 = new tu8(5, nd6.L0(2131742899), "callsSectionRow", nd6.L0(2131747617), R.drawable.msg_notifications, new bx1(eVar, (byte) 23));
        final byte b4 = 5;
        tu8 tu8Var29 = new tu8(6, nd6.L0(2131753694), "badgeNumberSection", nd6.L0(2131747617), R.drawable.msg_notifications, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b5 = 17;
        tu8 tu8Var30 = new tu8(7, nd6.L0(2131748941), "inappSectionRow", nd6.L0(2131747617), R.drawable.msg_notifications, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8 tu8Var31 = new tu8(8, nd6.L0(2131751723), "contactJoinedRow", nd6.L0(2131747617), R.drawable.msg_notifications, new bx1(eVar, (byte) 27));
        tu8Var31.h = "tg://settings/notifications/new-contacts";
        final byte b6 = 28;
        tu8 tu8Var32 = new tu8(9, nd6.L0(2131746923), "pinnedMessageRow", nd6.L0(2131747617), R.drawable.msg_notifications, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b6;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var32.h = "tg://settings/notifications/pinned-messages";
        tu8 tu8Var33 = new tu8(10, nd6.L0(2131745807), "resetNotificationsRow", nd6.L0(2131747617), R.drawable.msg_notifications, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var33.h = "tg://settings/notifications/reset";
        tu8 tu8Var34 = new tu8(11, nd6.L0(2131747571), "notificationsServiceRow", nd6.L0(2131747617), R.drawable.msg_notifications, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var35 = new tu8(12, nd6.L0(2131747570), "notificationsServiceConnectionRow", nd6.L0(2131747617), R.drawable.msg_notifications, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b7;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var36 = new tu8(13, nd6.L0(2131745970), "repeatRow", nd6.L0(2131747617), R.drawable.msg_notifications, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b8;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var37 = new tu8(100, nd6.L0(2131746468), R.drawable.msg_secret, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b9;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var37.h = "tg://settings/privacy";
        final byte b10 = 25;
        tu8 tu8Var38 = new tu8(op7.t1, nd6.L0(2131743561), nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b10;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var38.h = "tg://settings/privacy/2sv";
        final byte b11 = 0;
        tu8 tu8Var39 = new tu8(op7.H1, nd6.L0(2131753811), nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: qu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b12) {
                    case 0:
                        if (aec.h(i).q0 >= 0) {
                            eVar2.presentFragment(new w70());
                            break;
                        }
                        break;
                    default:
                        if (!aec.h(i).p()) {
                            d41 b0 = d41.b0(eVar2);
                            b0.getClass();
                            c31 c31Var = new c31(b0.X(), null);
                            byte b13 = 0;
                            c31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = nd6.M0(2131746452, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a41(b0, b13), indexOf, lastIndexOf - 1, 33);
                            }
                            c31Var.b.setText(spannableStringBuilder);
                            c31Var.b.setSingleLine(false);
                            c31Var.b.setMaxLines(2);
                            b0.b(c31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        tu8Var39.h = "tg://settings/privacy/auto-delete";
        final byte b12 = 26;
        tu8 tu8Var40 = new tu8(op7.s1, nd6.L0(2131747352), nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var40.h = "tg://settings/privacy/passcode";
        tu8 tu8Var41 = null;
        if (rha.i1) {
            tu8Var = tu8Var38;
            final byte b13 = 29;
            tu8Var2 = new tu8(op7.I1, nd6.L0(2131751135), "emailLoginRow", nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: pu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b13;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b22) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            break;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            break;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            break;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            break;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            break;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            break;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            break;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            break;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            break;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            break;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            break;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var2.h = "tg://settings/privacy/login-email";
        } else {
            tu8Var = tu8Var38;
            tu8Var2 = null;
        }
        final byte b14 = 0;
        tu8 tu8Var42 = new tu8(101, nd6.L0(2131753642), nd6.L0(2131746468), R.drawable.msg_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var42.h = "tg://settings/privacy/blocked";
        final byte b15 = 1;
        tu8 tu8Var43 = new tu8(op7.u1, nd6.L0(2131745247), R.drawable.msg2_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var43.h = "tg://settings/devices";
        final byte b16 = 2;
        tu8 tu8Var44 = new tu8(op7.p1, nd6.L0(2131746487), nd6.L0(2131746468), R.drawable.msg_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var44.h = "tg://settings/privacy/phone-number/";
        final byte b17 = 3;
        tu8 tu8Var45 = new tu8(op7.m1, nd6.L0(2131746512), nd6.L0(2131746468), R.drawable.msg_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b17;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var45.h = "tg://settings/privacy/last-seen";
        final byte b18 = 4;
        tu8 tu8Var46 = new tu8(op7.n1, nd6.L0(2131746474), nd6.L0(2131746468), R.drawable.msg_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var46.h = "tg://settings/privacy/profile-photos";
        final byte b19 = 5;
        tu8 tu8Var47 = new tu8(op7.o1, nd6.L0(2131746534), nd6.L0(2131746468), R.drawable.msg_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b19;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var47.h = "tg://settings/privacy/forwards";
        final byte b20 = 6;
        tu8 tu8Var48 = new tu8(op7.F1, nd6.L0(2131746497), nd6.L0(2131746468), R.drawable.msg_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var48.h = "tg://settings/privacy/calls/p2p";
        final byte b21 = 7;
        tu8 tu8Var49 = new tu8(op7.q1, nd6.L0(2131752545), nd6.L0(2131746468), R.drawable.msg_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var49.h = "tg://settings/privacy/calls";
        final byte b22 = 9;
        tu8 tu8Var50 = new tu8(op7.r1, nd6.L0(2131746514), nd6.L0(2131746468), R.drawable.msg_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var50.h = "tg://settings/privacy/invites";
        final byte b23 = 1;
        tu8 tu8Var51 = new tu8(op7.G1, nd6.L0(2131746455), nd6.L0(2131746468), R.drawable.msg_secret, new Runnable() { // from class: qu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b23;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b122) {
                    case 0:
                        if (aec.h(i).q0 >= 0) {
                            eVar2.presentFragment(new w70());
                            break;
                        }
                        break;
                    default:
                        if (!aec.h(i).p()) {
                            d41 b0 = d41.b0(eVar2);
                            b0.getClass();
                            c31 c31Var = new c31(b0.X(), null);
                            byte b132 = 0;
                            c31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = nd6.M0(2131746452, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a41(b0, b132), indexOf, lastIndexOf - 1, 33);
                            }
                            c31Var.b.setText(spannableStringBuilder);
                            c31Var.b.setSingleLine(false);
                            c31Var.b.setMaxLines(2);
                            b0.b(c31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        tu8Var51.h = "tg://settings/privacy/voice";
        if (ye7.t1(currentAccount).m4.T0.f()) {
            tu8Var3 = tu8Var51;
            final byte b24 = 11;
            tu8Var4 = new tu8(121, nd6.L0(2131754132), "newChatsRow", nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: ru8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b24;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b32) {
                        case 0:
                            iq8 iq8Var = new iq8();
                            iq8Var.getMessagesController().G0(true);
                            eVar2.presentFragment(iq8Var);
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
                            jn8 jn8Var = new jn8(eVar2, 1, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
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
                            jn8 jn8Var2 = new jn8(eVar2, 2, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
                            eVar2.presentFragment(new z71());
                            return;
                        case 28:
                            eVar2.presentFragment(new z71());
                            return;
                        default:
                            jn8 jn8Var3 = new jn8(eVar2, 8, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (aec.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rj6(i));
                    }
                }
            });
            tu8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            tu8Var3 = tu8Var51;
            tu8Var4 = null;
        }
        final byte b25 = 12;
        tu8 tu8Var52 = new tu8(op7.w1, nd6.L0(2131751529), "deleteAccountRow", nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var52.h = "tg://settings/privacy/self-destruct";
        final byte b26 = 13;
        tu8 tu8Var53 = new tu8(op7.x1, nd6.L0(2131746494), "paymentsClearRow", nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var53.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b27 = 14;
        tu8 tu8Var54 = new tu8(op7.y1, nd6.L0(2131742510), nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var54.h = "tg://settings/privacy/active-websites";
        final byte b28 = 15;
        tu8 tu8Var55 = new tu8(op7.z1, nd6.L0(2131743917), "contactsDeleteRow", nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var55.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b29 = 16;
        tu8 tu8Var56 = new tu8(op7.A1, nd6.L0(2131743919), "contactsSyncRow", nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b29;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var56.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b30 = 17;
        tu8 tu8Var57 = new tu8(op7.B1, nd6.L0(2131744033), "contactsSuggestRow", nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b30;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var57.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b31 = 19;
        tu8 tu8Var58 = new tu8(op7.C1, nd6.L0(2131748411), "secretMapRow", nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var58.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b32 = 20;
        tu8 tu8Var59 = new tu8(op7.D1, nd6.L0(2131745380), "secretWebpageRow", nd6.L0(2131746468), R.drawable.msg2_secret, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var59.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b33 = 22;
        tu8 tu8Var60 = new tu8(op7.E1, nd6.L0(2131751388), R.drawable.msg2_devices, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var60.h = "tg://settings/devices";
        final byte b34 = 23;
        tu8 tu8Var61 = new tu8(121, nd6.L0(2131743829), "terminateAllSessionsRow", nd6.L0(2131751388), R.drawable.msg2_devices, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var61.h = "tg://settings/devices/terminate-sessions";
        final byte b35 = 24;
        tu8 tu8Var62 = new tu8(op7.F1, nd6.L0(2131748639), nd6.L0(2131751388), R.drawable.msg2_devices, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var62.h = "tg://settings/devices/link-desktop";
        final byte b36 = 25;
        tu8 tu8Var63 = new tu8(op7.d3, nd6.L0(2131751610), R.drawable.msg2_data, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var63.h = "tg://settings/privacy/data-settings";
        final byte b37 = 26;
        tu8 tu8Var64 = new tu8(op7.e3, nd6.L0(2131751609), "usageSectionRow", nd6.L0(2131751610), R.drawable.msg2_data, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        final byte b38 = 27;
        tu8 tu8Var65 = new tu8(op7.f3, nd6.L0(2131744441), nd6.L0(2131751610), R.drawable.msg2_data, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8Var65.h = "tg://settings/data/storage";
        final byte b39 = 28;
        tu8 tu8Var66 = new tu8(203, nd6.L0(2131748782), "keepMediaRow", nd6.L0(2131751610), nd6.L0(2131744441), R.drawable.msg2_data, new Runnable() { // from class: ru8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        iq8 iq8Var = new iq8();
                        iq8Var.getMessagesController().G0(true);
                        eVar2.presentFragment(iq8Var);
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
                        jn8 jn8Var = new jn8(eVar2, 1, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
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
                        jn8 jn8Var2 = new jn8(eVar2, 2, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
                        eVar2.presentFragment(new z71());
                        return;
                    case 28:
                        eVar2.presentFragment(new z71());
                        return;
                    default:
                        jn8 jn8Var3 = new jn8(eVar2, 8, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (aec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rj6(i));
                }
            }
        });
        tu8 tu8Var67 = new tu8(op7.h3, nd6.L0(2131752008), "cacheRow", nd6.L0(2131751610), nd6.L0(2131744441), R.drawable.msg2_data, new su8(eVar, (byte) 0));
        tu8 tu8Var68 = new tu8(op7.i3, nd6.L0(2131748496), "databaseRow", nd6.L0(2131751610), nd6.L0(2131744441), R.drawable.msg2_data, new su8(eVar, (byte) 1));
        tu8 tu8Var69 = new tu8(op7.j3, nd6.L0(2131748020), nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 2));
        tu8Var69.h = "tg://settings/data/usage";
        tu8 tu8Var70 = new tu8(op7.k3, nd6.L0(2131753728), "mediaDownloadSectionRow", nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 4));
        tu8 tu8Var71 = new tu8(op7.l3, nd6.L0(2131742483), nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 5));
        tu8 tu8Var72 = new tu8(op7.m3, nd6.L0(2131742485), nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 6));
        tu8 tu8Var73 = new tu8(210, nd6.L0(2131742484), nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 7));
        tu8 tu8Var74 = new tu8(op7.n3, nd6.L0(2131745806), "resetDownloadRow", nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 8));
        tu8Var74.h = "tg://settings/data/auto-download/reset";
        tu8 tu8Var75 = new tu8(op7.r3, nd6.L0(2131744059), "streamSectionRow", nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 9));
        tu8 tu8Var76 = new tu8(op7.s3, nd6.L0(2131751077), "enableStreamRow", nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 11));
        tu8 tu8Var77 = new tu8(op7.t3, nd6.L0(2131752545), "callsSectionRow", nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 12));
        tu8 tu8Var78 = new tu8(op7.u3, nd6.L0(2131742849), "useLessDataForCallsRow", nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 13));
        tu8Var78.h = "tg://settings/data/use-less-data";
        tu8 tu8Var79 = new tu8(op7.v3, nd6.L0(2131742878), "quickRepliesRow", nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 14));
        tu8 tu8Var80 = new tu8(op7.w3, nd6.L0(2131746296), nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 16));
        tu8Var80.h = "tg://settings/data/proxy";
        tu8 tu8Var81 = new tu8(op7.v1, nd6.L0(2131746538), "clearDraftsRow", nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 17));
        tu8Var81.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        tu8 tu8Var82 = new tu8(op7.y3, nd6.L0(2131745625), "saveToGallerySectionRow", nd6.L0(2131751610), R.drawable.msg2_data, new su8(eVar, (byte) 18));
        tu8 tu8Var83 = new tu8(op7.z3, nd6.L0(2131745615), "saveToGalleryPeerRow", nd6.L0(2131751610), nd6.L0(2131745625), R.drawable.msg2_data, new su8(eVar, (byte) 19));
        tu8Var83.h = "tg://settings/data/save-to-photos/chats";
        tu8 tu8Var84 = new tu8(op7.A3, nd6.L0(2131745622), "saveToGalleryGroupsRow", nd6.L0(2131751610), nd6.L0(2131745625), R.drawable.msg2_data, new su8(eVar, (byte) 20));
        tu8Var84.h = "tg://settings/data/save-to-photos/groups";
        tu8 tu8Var85 = new tu8(op7.B3, nd6.L0(2131745624), "saveToGalleryChannelsRow", nd6.L0(2131751610), nd6.L0(2131745625), R.drawable.msg2_data, new bx1(eVar, (byte) 6));
        tu8Var85.h = "tg://settings/data/save-to-photos/channels";
        tu8 tu8Var86 = new tu8(op7.W4, nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 7));
        tu8Var86.h = "tg://settings/appearance/themes";
        tu8 tu8Var87 = new tu8(op7.X4, nd6.L0(2131743812), "textSizeHeaderRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 8));
        tu8Var87.h = "tg://settings/appearance/text-size";
        tu8 tu8Var88 = new tu8(op7.Y4, nd6.L0(2131752499), nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 9));
        tu8Var88.h = "tg://settings/appearance/wallpapers";
        tu8 tu8Var89 = new tu8(op7.Z4, nd6.L0(2131745234), null, nd6.L0(2131752143), nd6.L0(2131752177), R.drawable.msg2_discussion, new bx1(eVar, (byte) 10));
        tu8 tu8Var90 = new tu8(op7.a5, nd6.L0(2131745803), "resetRow", nd6.L0(2131752143), nd6.L0(2131752177), R.drawable.msg2_discussion, new bx1(eVar, (byte) 12));
        tu8 tu8Var91 = new tu8(op7.c5, nd6.L0(2131751944), "themeHeaderRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 13));
        tu8 tu8Var92 = new tu8(op7.p5, nd6.L0(2131752827), null, nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 14));
        tu8 tu8Var93 = new tu8(op7.q5, nd6.L0(2131751645), "createNewThemeRow", nd6.L0(2131752143), nd6.L0(2131752827), R.drawable.msg2_discussion, new bx1(eVar, (byte) 15));
        tu8Var93.h = "tg://settings/appearance/themes/create";
        tu8 tu8Var94 = new tu8(op7.r5, nd6.L0(2131752789), "bubbleRadiusHeaderRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 17));
        tu8Var94.h = "tg://settings/appearance/message-corners";
        tu8 tu8Var95 = new tu8(op7.s5, nd6.L0(2131752158), "chatListHeaderRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 18));
        tu8 tu8Var96 = new tu8(op7.t5, nd6.L0(2131752155), "swipeGestureHeaderRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 19));
        tu8 tu8Var97 = new tu8(op7.u5, nd6.L0(2131754201), "appIconHeaderRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 20));
        tu8Var97.h = "tg://settings/appearance/app-icon";
        tu8 tu8Var98 = new tu8(op7.b5, nd6.L0(2131753745), nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 21));
        tu8 tu8Var99 = new tu8(op7.y5, nd6.L0(2131747948), "nextMediaTapRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 22));
        tu8Var99.h = "tg://settings/appearance/tap-for-next-media";
        tu8 tu8Var100 = new tu8(op7.x5, nd6.L0(2131746122), "raiseToListenRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 24));
        tu8Var100.h = "tg://settings/data/raise-to-listen";
        tu8 tu8Var101 = new tu8(op7.g5, nd6.L0(2131746120), "raiseToSpeakRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 25));
        tu8Var101.h = "tg://settings/data/raise-to-speak";
        tu8 tu8Var102 = new tu8(op7.w5, nd6.L0(2131747127), "pauseOnMediaRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 26));
        tu8Var102.h = "tg://settings/data/pause-music";
        tu8 tu8Var103 = new tu8(op7.v5, nd6.L0(2131748161), "bluetoothScoRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 28));
        tu8 tu8Var104 = new tu8(op7.e5, nd6.L0(2131751371), "directShareRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new bx1(eVar, (byte) 29));
        final byte b40 = 0;
        tu8 tu8Var105 = new tu8(op7.h5, nd6.L0(2131745328), "sendByEnterRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b40;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b41 = 1;
        tu8 tu8Var106 = new tu8(op7.o5, nd6.L0(2131751300), "distanceRow", nd6.L0(2131752143), R.drawable.msg2_discussion, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b41;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b42 = 2;
        tu8 tu8Var107 = new tu8(600, nd6.L0(2131744482), R.drawable.msg2_sticker, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b42;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var107.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b43 = 3;
        tu8 tu8Var108 = new tu8(601, nd6.L0(2131744023), "suggestRow", nd6.L0(2131744482), R.drawable.msg2_sticker, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b43;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b44 = 4;
        tu8 tu8Var109 = new tu8(602, nd6.L0(2131750766), "featuredStickersHeaderRow", nd6.L0(2131744482), R.drawable.msg2_sticker, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b44;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b45 = 6;
        tu8 tu8Var110 = new tu8(603, nd6.L0(2131748401), null, nd6.L0(2131744482), R.drawable.msg2_sticker, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b45;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b46 = 7;
        tu8 tu8Var111 = new tu8(604, nd6.L0(2131754089), null, nd6.L0(2131744482), R.drawable.msg2_sticker, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b46;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var111.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b47 = 9;
        tu8 tu8Var112 = new tu8(605, nd6.L0(2131754094), null, nd6.L0(2131744482), R.drawable.msg2_sticker, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b47;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b48 = 10;
        tu8 tu8Var113 = new tu8(606, nd6.L0(2131748756), "largeEmojiRow", nd6.L0(2131744482), R.drawable.msg2_sticker, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b48;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var113.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b49 = 11;
        tu8 tu8Var114 = new tu8(607, nd6.L0(2131748444), null, nd6.L0(2131746763), nd6.L0(2131748572), R.drawable.msg2_battery, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b49;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b50 = 12;
        tu8 tu8Var115 = new tu8(608, nd6.L0(2131751129), null, nd6.L0(2131744482), R.drawable.input_smile, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b50;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var115.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b51 = 13;
        tu8 tu8Var116 = new tu8(609, nd6.L0(2131744037), "suggestAnimatedEmojiRow", nd6.L0(2131744482), nd6.L0(2131751129), R.drawable.input_smile, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b51;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b52 = 14;
        tu8 tu8Var117 = new tu8(610, nd6.L0(2131750768), "featuredStickersHeaderRow", nd6.L0(2131744482), nd6.L0(2131751129), R.drawable.input_smile, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b52;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b53 = 15;
        tu8 tu8Var118 = new tu8(611, nd6.L0(2131751283), null, nd6.L0(2131744482), R.drawable.msg2_sticker, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b53;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        final byte b54 = 16;
        tu8 tu8Var119 = new tu8(700, nd6.L0(2131750624), null, R.drawable.msg2_folder, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b54;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var119.h = "tg://settings/folders";
        final byte b55 = 25;
        tu8 tu8Var120 = new tu8(701, nd6.L0(2131751649), "createFilterRow", nd6.L0(2131750624), R.drawable.msg2_folder, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b55;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var120.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            tu8Var5 = tu8Var120;
            tu8Var6 = tu8Var111;
            tu8Var7 = tu8Var113;
            final byte b56 = 6;
            tu8Var8 = tu8Var115;
            tu8Var9 = new tu8(800, nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: pu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b56;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            break;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            break;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            break;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            break;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            break;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            break;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            break;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            break;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            break;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            break;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            break;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var5 = tu8Var120;
            tu8Var6 = tu8Var111;
            tu8Var7 = tu8Var113;
            tu8Var8 = tu8Var115;
            tu8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b57 = 17;
            tu8Var10 = new tu8(801, nd6.L0(2131746695), nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: pu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b57;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            break;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            break;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            break;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            break;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            break;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            break;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            break;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            break;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            break;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            break;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            break;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b58 = 27;
            tu8Var11 = new tu8(802, nd6.L0(2131746704), nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: pu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b58;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            break;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            break;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            break;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            break;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            break;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            break;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            break;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            break;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            break;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            break;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            break;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            final byte b59 = 8;
            tu8Var12 = new tu8(803, nd6.L0(2131746661), nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: ru8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b59;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            iq8 iq8Var = new iq8();
                            iq8Var.getMessagesController().G0(true);
                            eVar2.presentFragment(iq8Var);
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
                            jn8 jn8Var = new jn8(eVar2, 1, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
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
                            jn8 jn8Var2 = new jn8(eVar2, 2, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
                            eVar2.presentFragment(new z71());
                            return;
                        case 28:
                            eVar2.presentFragment(new z71());
                            return;
                        default:
                            jn8 jn8Var3 = new jn8(eVar2, 8, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (aec.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rj6(i));
                    }
                }
            });
        } else {
            tu8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            final byte b60 = 18;
            tu8Var13 = new tu8(804, nd6.L0(2131746709), nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: ru8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b60;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            iq8 iq8Var = new iq8();
                            iq8Var.getMessagesController().G0(true);
                            eVar2.presentFragment(iq8Var);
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
                            jn8 jn8Var = new jn8(eVar2, 1, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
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
                            jn8 jn8Var2 = new jn8(eVar2, 2, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
                            eVar2.presentFragment(new z71());
                            return;
                        case 28:
                            eVar2.presentFragment(new z71());
                            return;
                        default:
                            jn8 jn8Var3 = new jn8(eVar2, 8, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (aec.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rj6(i));
                    }
                }
            });
        } else {
            tu8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b61 = 29;
            tu8Var14 = new tu8(805, nd6.L0(2131746659), nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: ru8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b61;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            iq8 iq8Var = new iq8();
                            iq8Var.getMessagesController().G0(true);
                            eVar2.presentFragment(iq8Var);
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
                            jn8 jn8Var = new jn8(eVar2, 1, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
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
                            jn8 jn8Var2 = new jn8(eVar2, 2, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
                            eVar2.presentFragment(new z71());
                            return;
                        case 28:
                            eVar2.presentFragment(new z71());
                            return;
                        default:
                            jn8 jn8Var3 = new jn8(eVar2, 8, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (aec.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rj6(i));
                    }
                }
            });
        } else {
            tu8Var14 = null;
        }
        tu8 tu8Var121 = F(currentAccount, 3) ? new tu8(806, nd6.L0(2131746689), nd6.L0(2131743852), R.drawable.msg_settings_premium, new su8(eVar, (byte) 10)) : null;
        tu8 tu8Var122 = F(currentAccount, 4) ? new tu8(807, nd6.L0(2131746680), nd6.L0(2131743852), R.drawable.msg_settings_premium, new su8(eVar, (byte) 21)) : null;
        tu8 tu8Var123 = F(currentAccount, 5) ? new tu8(808, nd6.L0(2131746673), nd6.L0(2131743852), R.drawable.msg_settings_premium, new bx1(eVar, (byte) 16)) : null;
        if (F(currentAccount, 9)) {
            final byte b62 = 8;
            tu8Var15 = new tu8(809, nd6.L0(2131746722), nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: ou8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b62;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            mk9.o(0, eVar2);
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
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 8:
                            jn8 jn8Var = new jn8(eVar2, 9, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ht(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(3);
                            oa6Var.a0(2);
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
                            eVar2.presentFragment(new c79());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            jn8 jn8Var2 = new jn8(eVar2, 6, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
                            break;
                        case 19:
                            jn8 jn8Var3 = new jn8(eVar2, 7, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            break;
                        case 20:
                            jn8 jn8Var4 = new jn8(eVar2, 10, false);
                            jn8Var4.G0();
                            eVar2.showDialog(jn8Var4);
                            break;
                        case 21:
                            jn8 jn8Var5 = new jn8(eVar2, 12, false);
                            jn8Var5.G0();
                            eVar2.showDialog(jn8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new oa6());
                            break;
                        case 23:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.a0(3);
                            break;
                        case 24:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.b0(3);
                            oa6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(3);
                            oa6Var4.a0(2);
                            break;
                        case 27:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(28700);
                            oa6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            tu8Var15 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b63 = 18;
            tu8Var16 = new tu8(810, nd6.L0(2131746684), nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: ou8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b63;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            mk9.o(0, eVar2);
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
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 8:
                            jn8 jn8Var = new jn8(eVar2, 9, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ht(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(3);
                            oa6Var.a0(2);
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
                            eVar2.presentFragment(new c79());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            jn8 jn8Var2 = new jn8(eVar2, 6, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
                            break;
                        case 19:
                            jn8 jn8Var3 = new jn8(eVar2, 7, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            break;
                        case 20:
                            jn8 jn8Var4 = new jn8(eVar2, 10, false);
                            jn8Var4.G0();
                            eVar2.showDialog(jn8Var4);
                            break;
                        case 21:
                            jn8 jn8Var5 = new jn8(eVar2, 12, false);
                            jn8Var5.G0();
                            eVar2.showDialog(jn8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new oa6());
                            break;
                        case 23:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.a0(3);
                            break;
                        case 24:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.b0(3);
                            oa6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(3);
                            oa6Var4.a0(2);
                            break;
                        case 27:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(28700);
                            oa6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            tu8Var16 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b64 = 19;
            tu8Var17 = new tu8(811, nd6.L0(2131746719), nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: ou8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b64;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            mk9.o(0, eVar2);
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
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 8:
                            jn8 jn8Var = new jn8(eVar2, 9, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ht(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(3);
                            oa6Var.a0(2);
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
                            eVar2.presentFragment(new c79());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            jn8 jn8Var2 = new jn8(eVar2, 6, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
                            break;
                        case 19:
                            jn8 jn8Var3 = new jn8(eVar2, 7, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            break;
                        case 20:
                            jn8 jn8Var4 = new jn8(eVar2, 10, false);
                            jn8Var4.G0();
                            eVar2.showDialog(jn8Var4);
                            break;
                        case 21:
                            jn8 jn8Var5 = new jn8(eVar2, 12, false);
                            jn8Var5.G0();
                            eVar2.showDialog(jn8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new oa6());
                            break;
                        case 23:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.a0(3);
                            break;
                        case 24:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.b0(3);
                            oa6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(3);
                            oa6Var4.a0(2);
                            break;
                        case 27:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(28700);
                            oa6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            tu8Var17 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b65 = 20;
            tu8Var18 = new tu8(812, nd6.L0(2131746717), nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: ou8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b65;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            mk9.o(0, eVar2);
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
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 8:
                            jn8 jn8Var = new jn8(eVar2, 9, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ht(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(3);
                            oa6Var.a0(2);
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
                            eVar2.presentFragment(new c79());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            jn8 jn8Var2 = new jn8(eVar2, 6, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
                            break;
                        case 19:
                            jn8 jn8Var3 = new jn8(eVar2, 7, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            break;
                        case 20:
                            jn8 jn8Var4 = new jn8(eVar2, 10, false);
                            jn8Var4.G0();
                            eVar2.showDialog(jn8Var4);
                            break;
                        case 21:
                            jn8 jn8Var5 = new jn8(eVar2, 12, false);
                            jn8Var5.G0();
                            eVar2.showDialog(jn8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new oa6());
                            break;
                        case 23:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.a0(3);
                            break;
                        case 24:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.b0(3);
                            oa6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(3);
                            oa6Var4.a0(2);
                            break;
                        case 27:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(28700);
                            oa6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            tu8Var18 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b66 = 21;
            tu8Var19 = new tu8(813, nd6.L0(2131746701), nd6.L0(2131743852), R.drawable.msg_settings_premium, new Runnable() { // from class: ou8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b66;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            mk9.o(0, eVar2);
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
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 8:
                            jn8 jn8Var = new jn8(eVar2, 9, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ht(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(3);
                            oa6Var.a0(2);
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
                            eVar2.presentFragment(new c79());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            jn8 jn8Var2 = new jn8(eVar2, 6, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
                            break;
                        case 19:
                            jn8 jn8Var3 = new jn8(eVar2, 7, false);
                            jn8Var3.G0();
                            eVar2.showDialog(jn8Var3);
                            break;
                        case 20:
                            jn8 jn8Var4 = new jn8(eVar2, 10, false);
                            jn8Var4.G0();
                            eVar2.showDialog(jn8Var4);
                            break;
                        case 21:
                            jn8 jn8Var5 = new jn8(eVar2, 12, false);
                            jn8Var5.G0();
                            eVar2.showDialog(jn8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new oa6());
                            break;
                        case 23:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.a0(3);
                            break;
                        case 24:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.b0(3);
                            oa6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(3);
                            oa6Var4.a0(2);
                            break;
                        case 27:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(28700);
                            oa6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            tu8Var19 = null;
        }
        final byte b67 = 22;
        tu8 tu8Var124 = new tu8(900, nd6.L0(2131746763), null, R.drawable.msg2_battery, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b67;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var124.h = "tg://settings/power-saving";
        final byte b68 = 23;
        tu8 tu8Var125 = new tu8(901, nd6.L0(2131748572), nd6.L0(2131746763), R.drawable.msg2_battery, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b68;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var125.h = "tg://settings/power-saving/stickers";
        final byte b69 = 24;
        tu8 tu8Var126 = new tu8(902, nd6.L0(2131748584), null, nd6.L0(2131746763), nd6.L0(2131748572), R.drawable.msg2_battery, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b69;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b70 = 26;
        tu8 tu8Var127 = new tu8(903, nd6.L0(2131748586), null, nd6.L0(2131746763), nd6.L0(2131748572), R.drawable.msg2_battery, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b70;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b71 = 27;
        tu8 tu8Var128 = new tu8(904, nd6.L0(2131748577), nd6.L0(2131746763), R.drawable.msg2_battery, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b71;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        tu8Var128.h = "tg://settings/power-saving/emoji";
        final byte b72 = 29;
        tu8 tu8Var129 = new tu8(905, nd6.L0(2131748584), null, nd6.L0(2131746763), nd6.L0(2131748577), R.drawable.msg2_battery, new Runnable() { // from class: ou8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b72;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        mk9.o(0, eVar2);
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
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 8:
                        jn8 jn8Var = new jn8(eVar2, 9, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ht(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(3);
                        oa6Var.a0(2);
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
                        eVar2.presentFragment(new c79());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        jn8 jn8Var2 = new jn8(eVar2, 6, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
                        break;
                    case 19:
                        jn8 jn8Var3 = new jn8(eVar2, 7, false);
                        jn8Var3.G0();
                        eVar2.showDialog(jn8Var3);
                        break;
                    case 20:
                        jn8 jn8Var4 = new jn8(eVar2, 10, false);
                        jn8Var4.G0();
                        eVar2.showDialog(jn8Var4);
                        break;
                    case 21:
                        jn8 jn8Var5 = new jn8(eVar2, 12, false);
                        jn8Var5.G0();
                        eVar2.showDialog(jn8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new oa6());
                        break;
                    case 23:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.a0(3);
                        break;
                    case 24:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.b0(3);
                        oa6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(3);
                        oa6Var4.a0(2);
                        break;
                    case 27:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(28700);
                        oa6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b73 = 0;
        tu8 tu8Var130 = new tu8(906, nd6.L0(2131748583), null, nd6.L0(2131746763), nd6.L0(2131748577), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b73;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var131 = new tu8(907, nd6.L0(2131748586), null, nd6.L0(2131746763), nd6.L0(2131748577), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b74;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var132 = new tu8(908, nd6.L0(2131748578), nd6.L0(2131746763), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b75;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var132.h = "tg://settings/power-saving/effects";
        final byte b76 = 3;
        tu8 tu8Var133 = new tu8(909, nd6.L0(2131748581), null, nd6.L0(2131746763), nd6.L0(2131748578), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b76;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var133.h = "tg://settings/power-saving/background";
        final byte b77 = 4;
        tu8 tu8Var134 = new tu8(910, nd6.L0(2131748569), null, nd6.L0(2131746763), nd6.L0(2131748578), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b77;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var135 = new tu8(911, nd6.L0(2131748573), null, nd6.L0(2131746763), nd6.L0(2131748578), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b78;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        if (rha.o() >= 1) {
            final byte b79 = 7;
            tu8Var20 = new tu8(op7.w5, nd6.L0(2131748580), null, nd6.L0(2131746763), nd6.L0(2131748578), R.drawable.msg2_battery, new Runnable() { // from class: pu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b79;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            break;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            break;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            break;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            break;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            break;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            break;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            break;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            break;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            break;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            break;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            break;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var20 = null;
        }
        final byte b80 = 8;
        tu8 tu8Var136 = new tu8(912, nd6.L0(2131748574), null, nd6.L0(2131746763), nd6.L0(2131748578), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b80;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8 tu8Var137 = new tu8(913, nd6.L0(2131748579), nd6.L0(2131746763), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var137.h = "tg://settings/power-saving/call-animations";
        final byte b82 = 11;
        tu8 tu8Var138 = new tu8(op7.q3, nd6.L0(2131748582), nd6.L0(2131746763), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var138.h = "tg://settings/power-saving/videos";
        final byte b83 = 12;
        tu8 tu8Var139 = new tu8(op7.p3, nd6.L0(2131748585), nd6.L0(2131746763), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var139.h = "tg://settings/power-saving/gifs";
        final byte b84 = 13;
        tu8 tu8Var140 = new tu8(914, nd6.L0(2131748568), nd6.L0(2131746763), R.drawable.msg2_battery, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var140.h = "tg://settings/power-saving/transitions";
        final byte b85 = 14;
        tu8 tu8Var141 = new tu8(400, nd6.L0(2131748776), R.drawable.msg2_language, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var141.h = "tg://settings/language";
        final byte b86 = 15;
        tu8 tu8Var142 = new tu8(405, nd6.L0(2131745023), nd6.L0(2131748776), R.drawable.msg2_language, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b86;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var142.h = "tg://settings/language/show-button";
        if (ye7.t1(currentAccount).j4.r()) {
            final byte b87 = 16;
            tu8 tu8Var143 = new tu8(406, nd6.L0(2131751291), nd6.L0(2131748776), R.drawable.msg2_language, new Runnable() { // from class: pu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b87;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            oa6 oa6Var = new oa6();
                            eVar2.presentFragment(oa6Var);
                            oa6Var.b0(28700);
                            oa6Var.a0(8200);
                            break;
                        case 1:
                            oa6 oa6Var2 = new oa6();
                            eVar2.presentFragment(oa6Var2);
                            oa6Var2.b0(28700);
                            oa6Var2.a0(4112);
                            break;
                        case 2:
                            oa6 oa6Var3 = new oa6();
                            eVar2.presentFragment(oa6Var3);
                            oa6Var3.a0(360928);
                            break;
                        case 3:
                            oa6 oa6Var4 = new oa6();
                            eVar2.presentFragment(oa6Var4);
                            oa6Var4.b0(360928);
                            oa6Var4.a0(32);
                            break;
                        case 4:
                            oa6 oa6Var5 = new oa6();
                            eVar2.presentFragment(oa6Var5);
                            oa6Var5.b0(360928);
                            oa6Var5.a0(64);
                            break;
                        case 5:
                            oa6 oa6Var6 = new oa6();
                            eVar2.presentFragment(oa6Var6);
                            oa6Var6.b0(360928);
                            oa6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            oa6 oa6Var7 = new oa6();
                            eVar2.presentFragment(oa6Var7);
                            oa6Var7.b0(360928);
                            oa6Var7.a0(256);
                            break;
                        case 8:
                            oa6 oa6Var8 = new oa6();
                            eVar2.presentFragment(oa6Var8);
                            oa6Var8.b0(360928);
                            oa6Var8.a0(32768);
                            break;
                        case 9:
                            oa6 oa6Var9 = new oa6();
                            eVar2.presentFragment(oa6Var9);
                            oa6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            oa6 oa6Var10 = new oa6();
                            eVar2.presentFragment(oa6Var10);
                            oa6Var10.a0(1024);
                            break;
                        case 12:
                            oa6 oa6Var11 = new oa6();
                            eVar2.presentFragment(oa6Var11);
                            oa6Var11.a0(2048);
                            break;
                        case 13:
                            oa6 oa6Var12 = new oa6();
                            eVar2.presentFragment(oa6Var12);
                            while (true) {
                                ArrayList arrayList = oa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ia6) arrayList.get(i)).f) {
                                    oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                            jn8 jn8Var = new jn8(eVar2, 0, false);
                            jn8Var.G0();
                            eVar2.showDialog(jn8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jk.R(eVar2, null));
                            break;
                        case 19:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                            break;
                        case 20:
                            m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                            jn8 jn8Var2 = new jn8(eVar2, 11, false);
                            jn8Var2.G0();
                            eVar2.showDialog(jn8Var2);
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
            tu8Var143.h = "tg://settings/language/do-not-translate";
            tu8Var41 = tu8Var143;
        }
        final byte b88 = 18;
        tu8 tu8Var144 = new tu8(402, nd6.L0(2131753947), nd6.L0(2131745175), R.drawable.msg2_help, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b88;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var144.h = "tg://settings/ask-question";
        final byte b89 = 19;
        tu8 tu8Var145 = new tu8(403, nd6.L0(2131743863), nd6.L0(2131745175), R.drawable.msg2_help, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b89;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var145.h = "tg://settings/faq";
        final byte b90 = 20;
        tu8 tu8Var146 = new tu8(404, nd6.L0(2131746480), nd6.L0(2131745175), R.drawable.msg2_help, new Runnable() { // from class: pu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b90;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        oa6 oa6Var = new oa6();
                        eVar2.presentFragment(oa6Var);
                        oa6Var.b0(28700);
                        oa6Var.a0(8200);
                        break;
                    case 1:
                        oa6 oa6Var2 = new oa6();
                        eVar2.presentFragment(oa6Var2);
                        oa6Var2.b0(28700);
                        oa6Var2.a0(4112);
                        break;
                    case 2:
                        oa6 oa6Var3 = new oa6();
                        eVar2.presentFragment(oa6Var3);
                        oa6Var3.a0(360928);
                        break;
                    case 3:
                        oa6 oa6Var4 = new oa6();
                        eVar2.presentFragment(oa6Var4);
                        oa6Var4.b0(360928);
                        oa6Var4.a0(32);
                        break;
                    case 4:
                        oa6 oa6Var5 = new oa6();
                        eVar2.presentFragment(oa6Var5);
                        oa6Var5.b0(360928);
                        oa6Var5.a0(64);
                        break;
                    case 5:
                        oa6 oa6Var6 = new oa6();
                        eVar2.presentFragment(oa6Var6);
                        oa6Var6.b0(360928);
                        oa6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        oa6 oa6Var7 = new oa6();
                        eVar2.presentFragment(oa6Var7);
                        oa6Var7.b0(360928);
                        oa6Var7.a0(256);
                        break;
                    case 8:
                        oa6 oa6Var8 = new oa6();
                        eVar2.presentFragment(oa6Var8);
                        oa6Var8.b0(360928);
                        oa6Var8.a0(32768);
                        break;
                    case 9:
                        oa6 oa6Var9 = new oa6();
                        eVar2.presentFragment(oa6Var9);
                        oa6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        oa6 oa6Var10 = new oa6();
                        eVar2.presentFragment(oa6Var10);
                        oa6Var10.a0(1024);
                        break;
                    case 12:
                        oa6 oa6Var11 = new oa6();
                        eVar2.presentFragment(oa6Var11);
                        oa6Var11.a0(2048);
                        break;
                    case 13:
                        oa6 oa6Var12 = new oa6();
                        eVar2.presentFragment(oa6Var12);
                        while (true) {
                            ArrayList arrayList = oa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ia6) arrayList.get(i)).f) {
                                oa6Var12.b.h1(new wh(oa6Var12, i, (byte) 11), 700, true);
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
                        jn8 jn8Var = new jn8(eVar2, 0, false);
                        jn8Var.G0();
                        eVar2.showDialog(jn8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jk.R(eVar2, null));
                        break;
                    case 19:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131743861, null));
                        break;
                    case 20:
                        m11.u(eVar2.getParentActivity(), nd6.M0(2131746478, null));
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
                        jn8 jn8Var2 = new jn8(eVar2, 11, false);
                        jn8Var2.G0();
                        eVar2.showDialog(jn8Var2);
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
        tu8Var146.h = "tg://settings/privacy-policy";
        return new tu8[]{tu8Var21, tu8Var22, tu8Var23, tu8Var24, tu8Var25, tu8Var26, tu8Var27, tu8Var28, tu8Var29, tu8Var30, tu8Var31, tu8Var32, tu8Var33, tu8Var34, tu8Var35, tu8Var36, tu8Var37, tu8Var, tu8Var39, tu8Var40, tu8Var2, tu8Var42, tu8Var43, tu8Var44, tu8Var45, tu8Var46, tu8Var47, tu8Var48, tu8Var49, tu8Var50, tu8Var3, tu8Var4, tu8Var52, tu8Var53, tu8Var54, tu8Var55, tu8Var56, tu8Var57, tu8Var58, tu8Var59, tu8Var60, tu8Var61, tu8Var62, tu8Var63, tu8Var64, tu8Var65, tu8Var66, tu8Var67, tu8Var68, tu8Var69, tu8Var70, tu8Var71, tu8Var72, tu8Var73, tu8Var74, tu8Var75, tu8Var76, tu8Var77, tu8Var78, tu8Var79, tu8Var80, tu8Var81, tu8Var82, tu8Var83, tu8Var84, tu8Var85, tu8Var86, tu8Var87, tu8Var88, tu8Var89, tu8Var90, tu8Var91, tu8Var92, tu8Var93, tu8Var94, tu8Var95, tu8Var96, tu8Var97, tu8Var98, tu8Var99, tu8Var100, tu8Var101, tu8Var102, tu8Var103, tu8Var104, tu8Var105, tu8Var106, tu8Var107, tu8Var108, tu8Var109, tu8Var110, tu8Var6, tu8Var112, tu8Var7, tu8Var114, tu8Var8, tu8Var116, tu8Var117, tu8Var118, tu8Var119, tu8Var5, tu8Var9, tu8Var10, tu8Var11, tu8Var12, tu8Var13, tu8Var14, tu8Var121, tu8Var122, tu8Var123, tu8Var15, tu8Var16, tu8Var17, tu8Var18, tu8Var19, tu8Var124, tu8Var125, tu8Var126, tu8Var127, tu8Var128, tu8Var129, tu8Var130, tu8Var131, tu8Var132, tu8Var133, tu8Var134, tu8Var135, tu8Var20, tu8Var136, tu8Var137, tu8Var138, tu8Var139, tu8Var140, tu8Var141, tu8Var142, tu8Var41, tu8Var144, tu8Var145, tu8Var146};
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 0;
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
            te4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof tu8) {
                ((tu8) obj2).g = i;
            } else if (obj2 instanceof le7) {
                ((le7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ye7.f1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = ye7.t1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(ye7.t1(i).i2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = nd6.M0(2131743861, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new o35(this, (byte) 22));
    }

    public final void I(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            aq3 aq3Var = Utilities.g;
            lr8 lr8Var = new lr8(this, str, (byte) 16);
            this.y = lr8Var;
            aq3Var.d(lr8Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(nd6.M0(2131745173, null));
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        f();
    }

    public final void J() {
        String[] strArr;
        tu8 tu8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            tu8[] tu8VarArr = this.c;
            if (i >= tu8VarArr.length) {
                break;
            }
            tu8 tu8Var2 = tu8VarArr[i];
            if (tu8Var2 != null) {
                hashMap.put(Integer.valueOf(tu8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ye7.f1().getStringSet("settingsSearchRecent2", null);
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
                        le7 le7Var = new le7(readString, strArr, serializedData.readString(false));
                        le7Var.d = readInt32;
                        arrayList.add(le7Var);
                    } else if (readInt322 == 1 && (tu8Var = (tu8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        tu8Var.g = readInt32;
                        arrayList.add(tu8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new jo7(this, (byte) 10));
    }

    @Override // aa9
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

    @Override // aa9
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

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((h75) view).setText(nd6.M0(2131745178, null));
                return;
            } else {
                if (i2 == 2) {
                    ((fh5) view).setText(nd6.M0(2131745165, null));
                    return;
                }
                return;
            }
        }
        xea xeaVar = (xea) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int k = ht2.k(1, i, arrayList);
                xeaVar.a((CharSequence) this.n.get(this.r.size() + k), ((le7) this.s.get(k)).b, true, k < this.r.size() - 1);
                return;
            } else {
                tu8 tu8Var = (tu8) arrayList.get(i);
                tu8 tu8Var2 = i > 0 ? (tu8) this.r.get(i - 1) : null;
                xeaVar.b((CharSequence) this.n.get(i), tu8Var.d, (tu8Var2 == null || tu8Var2.e != tu8Var.e) ? tu8Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int k2 = ht2.k(1, i, arrayList2);
            le7 le7Var = (le7) this.d.get(k2);
            xeaVar.a(le7Var.a, le7Var.b, true, k2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof tu8) {
            tu8 tu8Var3 = (tu8) obj;
            xeaVar.a(tu8Var3.a, tu8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof le7) {
            le7 le7Var2 = (le7) obj;
            xeaVar.a(le7Var2.a, le7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View fh5Var = i != 0 ? i != 1 ? new fh5(context, 16) : new h75(context, null) : new xea(context);
        fh5Var.setLayoutParams(new ja9(-1, -2));
        return new e99(fh5Var);
    }
}
