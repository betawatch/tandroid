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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class lu8 extends k99 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public ku8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public wp8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public lu8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (!ce7.s1(i).M3() || pdc.h(i).p()) {
            return i2 == -1 || ce7.s1(i).E0.get(i2, -1) != -1;
        }
        return false;
    }

    public static ku8[] H(final e eVar) {
        ku8 ku8Var;
        ku8 ku8Var2;
        ku8 ku8Var3;
        ku8 ku8Var4;
        ku8 ku8Var5;
        ku8 ku8Var6;
        ku8 ku8Var7;
        ku8 ku8Var8;
        ku8 ku8Var9;
        ku8 ku8Var10;
        ku8 ku8Var11;
        ku8 ku8Var12;
        ku8 ku8Var13;
        ku8 ku8Var14;
        ku8 ku8Var15;
        ku8 ku8Var16;
        ku8 ku8Var17;
        ku8 ku8Var18;
        ku8 ku8Var19;
        ku8 ku8Var20;
        final int currentAccount = eVar.getCurrentAccount();
        ku8 ku8Var21 = new ku8(500, sc6.L0(2131751221), 0, new wp8(eVar, eVar.getResourceProvider(), (byte) 16));
        final byte b = 28;
        ku8 ku8Var22 = new ku8(501, sc6.L0(2131752510), 0, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                e eVar2 = eVar;
                switch (b2) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var22.h = "tg://settings/edit/change-number";
        final byte b2 = 10;
        ku8 ku8Var23 = new ku8(502, sc6.L0(2131754461), 0, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b3) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var23.h = "tg://settings/edit/add-account";
        final byte b3 = 21;
        ku8 ku8Var24 = new ku8(1, sc6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var24.h = "tg://settings/notifications";
        ku8 ku8Var25 = new ku8(2, sc6.L0(2131747597), sc6.L0(2131747641), R.drawable.msg_notifications, new ju8(eVar, (byte) 3));
        ku8Var25.h = "tg://settings/notifications/private-chats";
        ku8 ku8Var26 = new ku8(3, sc6.L0(2131747626), sc6.L0(2131747641), R.drawable.msg_notifications, new ju8(eVar, (byte) 15));
        ku8Var26.h = "tg://settings/notifications/groups";
        ku8 ku8Var27 = new ku8(4, sc6.L0(2131747640), sc6.L0(2131747641), R.drawable.msg_notifications, new bw1(eVar, (byte) 11));
        ku8Var27.h = "tg://settings/notifications/channels";
        ku8 ku8Var28 = new ku8(5, sc6.L0(2131742923), "callsSectionRow", sc6.L0(2131747641), R.drawable.msg_notifications, new bw1(eVar, (byte) 23));
        final byte b4 = 5;
        ku8 ku8Var29 = new ku8(6, sc6.L0(2131753718), "badgeNumberSection", sc6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b5 = 17;
        ku8 ku8Var30 = new ku8(7, sc6.L0(2131748965), "inappSectionRow", sc6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8 ku8Var31 = new ku8(8, sc6.L0(2131751747), "contactJoinedRow", sc6.L0(2131747641), R.drawable.msg_notifications, new bw1(eVar, (byte) 27));
        ku8Var31.h = "tg://settings/notifications/new-contacts";
        final byte b6 = 28;
        ku8 ku8Var32 = new ku8(9, sc6.L0(2131746947), "pinnedMessageRow", sc6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b6;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var32.h = "tg://settings/notifications/pinned-messages";
        ku8 ku8Var33 = new ku8(10, sc6.L0(2131745831), "resetNotificationsRow", sc6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var33.h = "tg://settings/notifications/reset";
        ku8 ku8Var34 = new ku8(11, sc6.L0(2131747595), "notificationsServiceRow", sc6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var35 = new ku8(12, sc6.L0(2131747594), "notificationsServiceConnectionRow", sc6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b7;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var36 = new ku8(13, sc6.L0(2131745994), "repeatRow", sc6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b8;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var37 = new ku8(100, sc6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b9;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var37.h = "tg://settings/privacy";
        final byte b10 = 25;
        ku8 ku8Var38 = new ku8(ep7.t1, sc6.L0(2131743585), sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b10;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var38.h = "tg://settings/privacy/2sv";
        final byte b11 = 0;
        ku8 ku8Var39 = new ku8(ep7.H1, sc6.L0(2131753835), sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: hu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b12) {
                    case 0:
                        if (pdc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new w60());
                            break;
                        }
                        break;
                    default:
                        if (!pdc.h(i).p()) {
                            e31 b0 = e31.b0(eVar2);
                            b0.getClass();
                            d21 d21Var = new d21(b0.X(), null);
                            byte b13 = 0;
                            d21Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = sc6.M0(2131746476, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new b31(b0, b13), indexOf, lastIndexOf - 1, 33);
                            }
                            d21Var.b.setText(spannableStringBuilder);
                            d21Var.b.setSingleLine(false);
                            d21Var.b.setMaxLines(2);
                            b0.b(d21Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        ku8Var39.h = "tg://settings/privacy/auto-delete";
        final byte b12 = 26;
        ku8 ku8Var40 = new ku8(ep7.s1, sc6.L0(2131747376), sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var40.h = "tg://settings/privacy/passcode";
        ku8 ku8Var41 = null;
        if (kha.i1) {
            ku8Var = ku8Var38;
            final byte b13 = 29;
            ku8Var2 = new ku8(ep7.I1, sc6.L0(2131751159), "emailLoginRow", sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: gu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b13;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b22) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            break;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            break;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            break;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            break;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            break;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            break;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            break;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            break;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            break;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            break;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var2.h = "tg://settings/privacy/login-email";
        } else {
            ku8Var = ku8Var38;
            ku8Var2 = null;
        }
        final byte b14 = 0;
        ku8 ku8Var42 = new ku8(101, sc6.L0(2131753666), sc6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var42.h = "tg://settings/privacy/blocked";
        final byte b15 = 1;
        ku8 ku8Var43 = new ku8(ep7.u1, sc6.L0(2131745271), R.drawable.msg2_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var43.h = "tg://settings/devices";
        final byte b16 = 2;
        ku8 ku8Var44 = new ku8(ep7.p1, sc6.L0(2131746511), sc6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var44.h = "tg://settings/privacy/phone-number/";
        final byte b17 = 3;
        ku8 ku8Var45 = new ku8(ep7.m1, sc6.L0(2131746536), sc6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b17;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var45.h = "tg://settings/privacy/last-seen";
        final byte b18 = 4;
        ku8 ku8Var46 = new ku8(ep7.n1, sc6.L0(2131746498), sc6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var46.h = "tg://settings/privacy/profile-photos";
        final byte b19 = 5;
        ku8 ku8Var47 = new ku8(ep7.o1, sc6.L0(2131746558), sc6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b19;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var47.h = "tg://settings/privacy/forwards";
        final byte b20 = 6;
        ku8 ku8Var48 = new ku8(ep7.F1, sc6.L0(2131746521), sc6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var48.h = "tg://settings/privacy/calls/p2p";
        final byte b21 = 7;
        ku8 ku8Var49 = new ku8(ep7.q1, sc6.L0(2131752569), sc6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var49.h = "tg://settings/privacy/calls";
        final byte b22 = 9;
        ku8 ku8Var50 = new ku8(ep7.r1, sc6.L0(2131746538), sc6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var50.h = "tg://settings/privacy/invites";
        final byte b23 = 1;
        ku8 ku8Var51 = new ku8(ep7.G1, sc6.L0(2131746479), sc6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: hu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b23;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b122) {
                    case 0:
                        if (pdc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new w60());
                            break;
                        }
                        break;
                    default:
                        if (!pdc.h(i).p()) {
                            e31 b0 = e31.b0(eVar2);
                            b0.getClass();
                            d21 d21Var = new d21(b0.X(), null);
                            byte b132 = 0;
                            d21Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = sc6.M0(2131746476, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new b31(b0, b132), indexOf, lastIndexOf - 1, 33);
                            }
                            d21Var.b.setText(spannableStringBuilder);
                            d21Var.b.setSingleLine(false);
                            d21Var.b.setMaxLines(2);
                            b0.b(d21Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        ku8Var51.h = "tg://settings/privacy/voice";
        if (ce7.s1(currentAccount).l4.T0.f()) {
            ku8Var3 = ku8Var51;
            final byte b24 = 11;
            ku8Var4 = new ku8(121, sc6.L0(2131754156), "newChatsRow", sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: iu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b24;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b32) {
                        case 0:
                            bq8 bq8Var = new bq8();
                            bq8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(bq8Var);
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
                            an8 an8Var = new an8(eVar2, 1, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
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
                            an8 an8Var2 = new an8(eVar2, 2, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
                            eVar2.presentFragment(new a71());
                            return;
                        case 28:
                            eVar2.presentFragment(new a71());
                            return;
                        default:
                            an8 an8Var3 = new an8(eVar2, 8, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (pdc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new vi6(i));
                    }
                }
            });
            ku8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            ku8Var3 = ku8Var51;
            ku8Var4 = null;
        }
        final byte b25 = 12;
        ku8 ku8Var52 = new ku8(ep7.w1, sc6.L0(2131751553), "deleteAccountRow", sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var52.h = "tg://settings/privacy/self-destruct";
        final byte b26 = 13;
        ku8 ku8Var53 = new ku8(ep7.x1, sc6.L0(2131746518), "paymentsClearRow", sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var53.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b27 = 14;
        ku8 ku8Var54 = new ku8(ep7.y1, sc6.L0(2131742534), sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var54.h = "tg://settings/privacy/active-websites";
        final byte b28 = 15;
        ku8 ku8Var55 = new ku8(ep7.z1, sc6.L0(2131743941), "contactsDeleteRow", sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var55.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b29 = 16;
        ku8 ku8Var56 = new ku8(ep7.A1, sc6.L0(2131743943), "contactsSyncRow", sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b29;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var56.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b30 = 17;
        ku8 ku8Var57 = new ku8(ep7.B1, sc6.L0(2131744057), "contactsSuggestRow", sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b30;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var57.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b31 = 19;
        ku8 ku8Var58 = new ku8(ep7.C1, sc6.L0(2131748435), "secretMapRow", sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var58.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b32 = 20;
        ku8 ku8Var59 = new ku8(ep7.D1, sc6.L0(2131745404), "secretWebpageRow", sc6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var59.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b33 = 22;
        ku8 ku8Var60 = new ku8(ep7.E1, sc6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var60.h = "tg://settings/devices";
        final byte b34 = 23;
        ku8 ku8Var61 = new ku8(121, sc6.L0(2131743853), "terminateAllSessionsRow", sc6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var61.h = "tg://settings/devices/terminate-sessions";
        final byte b35 = 24;
        ku8 ku8Var62 = new ku8(ep7.F1, sc6.L0(2131748663), sc6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var62.h = "tg://settings/devices/link-desktop";
        final byte b36 = 25;
        ku8 ku8Var63 = new ku8(ep7.d3, sc6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var63.h = "tg://settings/privacy/data-settings";
        final byte b37 = 26;
        ku8 ku8Var64 = new ku8(ep7.e3, sc6.L0(2131751633), "usageSectionRow", sc6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        final byte b38 = 27;
        ku8 ku8Var65 = new ku8(ep7.f3, sc6.L0(2131744465), sc6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8Var65.h = "tg://settings/data/storage";
        final byte b39 = 28;
        ku8 ku8Var66 = new ku8(203, sc6.L0(2131748806), "keepMediaRow", sc6.L0(2131751634), sc6.L0(2131744465), R.drawable.msg2_data, new Runnable() { // from class: iu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        bq8 bq8Var = new bq8();
                        bq8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(bq8Var);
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
                        an8 an8Var = new an8(eVar2, 1, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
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
                        an8 an8Var2 = new an8(eVar2, 2, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
                        eVar2.presentFragment(new a71());
                        return;
                    case 28:
                        eVar2.presentFragment(new a71());
                        return;
                    default:
                        an8 an8Var3 = new an8(eVar2, 8, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (pdc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vi6(i));
                }
            }
        });
        ku8 ku8Var67 = new ku8(ep7.h3, sc6.L0(2131752032), "cacheRow", sc6.L0(2131751634), sc6.L0(2131744465), R.drawable.msg2_data, new ju8(eVar, (byte) 0));
        ku8 ku8Var68 = new ku8(ep7.i3, sc6.L0(2131748520), "databaseRow", sc6.L0(2131751634), sc6.L0(2131744465), R.drawable.msg2_data, new ju8(eVar, (byte) 1));
        ku8 ku8Var69 = new ku8(ep7.j3, sc6.L0(2131748044), sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 2));
        ku8Var69.h = "tg://settings/data/usage";
        ku8 ku8Var70 = new ku8(ep7.k3, sc6.L0(2131753752), "mediaDownloadSectionRow", sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 4));
        ku8 ku8Var71 = new ku8(ep7.l3, sc6.L0(2131742507), sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 5));
        ku8 ku8Var72 = new ku8(ep7.m3, sc6.L0(2131742509), sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 6));
        ku8 ku8Var73 = new ku8(ep7.n3, sc6.L0(2131742508), sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 7));
        ku8 ku8Var74 = new ku8(211, sc6.L0(2131745830), "resetDownloadRow", sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 8));
        ku8Var74.h = "tg://settings/data/auto-download/reset";
        ku8 ku8Var75 = new ku8(ep7.r3, sc6.L0(2131744083), "streamSectionRow", sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 9));
        ku8 ku8Var76 = new ku8(ep7.s3, sc6.L0(2131751101), "enableStreamRow", sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 11));
        ku8 ku8Var77 = new ku8(ep7.t3, sc6.L0(2131752569), "callsSectionRow", sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 12));
        ku8 ku8Var78 = new ku8(ep7.u3, sc6.L0(2131742873), "useLessDataForCallsRow", sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 13));
        ku8Var78.h = "tg://settings/data/use-less-data";
        ku8 ku8Var79 = new ku8(ep7.v3, sc6.L0(2131742902), "quickRepliesRow", sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 14));
        ku8 ku8Var80 = new ku8(ep7.w3, sc6.L0(2131746320), sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 16));
        ku8Var80.h = "tg://settings/data/proxy";
        ku8 ku8Var81 = new ku8(ep7.v1, sc6.L0(2131746562), "clearDraftsRow", sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 17));
        ku8Var81.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        ku8 ku8Var82 = new ku8(ep7.y3, sc6.L0(2131745649), "saveToGallerySectionRow", sc6.L0(2131751634), R.drawable.msg2_data, new ju8(eVar, (byte) 18));
        ku8 ku8Var83 = new ku8(ep7.z3, sc6.L0(2131745639), "saveToGalleryPeerRow", sc6.L0(2131751634), sc6.L0(2131745649), R.drawable.msg2_data, new ju8(eVar, (byte) 19));
        ku8Var83.h = "tg://settings/data/save-to-photos/chats";
        ku8 ku8Var84 = new ku8(ep7.A3, sc6.L0(2131745646), "saveToGalleryGroupsRow", sc6.L0(2131751634), sc6.L0(2131745649), R.drawable.msg2_data, new ju8(eVar, (byte) 20));
        ku8Var84.h = "tg://settings/data/save-to-photos/groups";
        ku8 ku8Var85 = new ku8(ep7.B3, sc6.L0(2131745648), "saveToGalleryChannelsRow", sc6.L0(2131751634), sc6.L0(2131745649), R.drawable.msg2_data, new bw1(eVar, (byte) 6));
        ku8Var85.h = "tg://settings/data/save-to-photos/channels";
        ku8 ku8Var86 = new ku8(ep7.W4, sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 7));
        ku8Var86.h = "tg://settings/appearance/themes";
        ku8 ku8Var87 = new ku8(ep7.X4, sc6.L0(2131743836), "textSizeHeaderRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 8));
        ku8Var87.h = "tg://settings/appearance/text-size";
        ku8 ku8Var88 = new ku8(ep7.Y4, sc6.L0(2131752523), sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 9));
        ku8Var88.h = "tg://settings/appearance/wallpapers";
        ku8 ku8Var89 = new ku8(ep7.Z4, sc6.L0(2131745258), null, sc6.L0(2131752167), sc6.L0(2131752201), R.drawable.msg2_discussion, new bw1(eVar, (byte) 10));
        ku8 ku8Var90 = new ku8(ep7.a5, sc6.L0(2131745827), "resetRow", sc6.L0(2131752167), sc6.L0(2131752201), R.drawable.msg2_discussion, new bw1(eVar, (byte) 12));
        ku8 ku8Var91 = new ku8(ep7.c5, sc6.L0(2131751968), "themeHeaderRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 13));
        ku8 ku8Var92 = new ku8(ep7.p5, sc6.L0(2131752851), null, sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 14));
        ku8 ku8Var93 = new ku8(ep7.q5, sc6.L0(2131751669), "createNewThemeRow", sc6.L0(2131752167), sc6.L0(2131752851), R.drawable.msg2_discussion, new bw1(eVar, (byte) 15));
        ku8Var93.h = "tg://settings/appearance/themes/create";
        ku8 ku8Var94 = new ku8(ep7.r5, sc6.L0(2131752813), "bubbleRadiusHeaderRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 17));
        ku8Var94.h = "tg://settings/appearance/message-corners";
        ku8 ku8Var95 = new ku8(ep7.s5, sc6.L0(2131752182), "chatListHeaderRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 18));
        ku8 ku8Var96 = new ku8(ep7.t5, sc6.L0(2131752179), "swipeGestureHeaderRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 19));
        ku8 ku8Var97 = new ku8(ep7.u5, sc6.L0(2131754225), "appIconHeaderRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 20));
        ku8Var97.h = "tg://settings/appearance/app-icon";
        ku8 ku8Var98 = new ku8(ep7.b5, sc6.L0(2131753769), sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 21));
        ku8 ku8Var99 = new ku8(ep7.y5, sc6.L0(2131747972), "nextMediaTapRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 22));
        ku8Var99.h = "tg://settings/appearance/tap-for-next-media";
        ku8 ku8Var100 = new ku8(ep7.x5, sc6.L0(2131746146), "raiseToListenRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 24));
        ku8Var100.h = "tg://settings/data/raise-to-listen";
        ku8 ku8Var101 = new ku8(ep7.g5, sc6.L0(2131746144), "raiseToSpeakRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 25));
        ku8Var101.h = "tg://settings/data/raise-to-speak";
        ku8 ku8Var102 = new ku8(ep7.w5, sc6.L0(2131747151), "pauseOnMediaRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 26));
        ku8Var102.h = "tg://settings/data/pause-music";
        ku8 ku8Var103 = new ku8(ep7.v5, sc6.L0(2131748185), "bluetoothScoRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 28));
        ku8 ku8Var104 = new ku8(ep7.e5, sc6.L0(2131751395), "directShareRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 29));
        final byte b40 = 0;
        ku8 ku8Var105 = new ku8(ep7.h5, sc6.L0(2131745352), "sendByEnterRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b40;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b41 = 1;
        ku8 ku8Var106 = new ku8(ep7.o5, sc6.L0(2131751324), "distanceRow", sc6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b41;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b42 = 2;
        ku8 ku8Var107 = new ku8(600, sc6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b42;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var107.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b43 = 3;
        ku8 ku8Var108 = new ku8(601, sc6.L0(2131744047), "suggestRow", sc6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b43;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b44 = 4;
        ku8 ku8Var109 = new ku8(602, sc6.L0(2131750790), "featuredStickersHeaderRow", sc6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b44;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b45 = 6;
        ku8 ku8Var110 = new ku8(603, sc6.L0(2131748425), null, sc6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b45;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b46 = 7;
        ku8 ku8Var111 = new ku8(604, sc6.L0(2131754113), null, sc6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b46;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var111.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b47 = 9;
        ku8 ku8Var112 = new ku8(605, sc6.L0(2131754118), null, sc6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b47;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b48 = 10;
        ku8 ku8Var113 = new ku8(606, sc6.L0(2131748780), "largeEmojiRow", sc6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b48;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var113.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b49 = 11;
        ku8 ku8Var114 = new ku8(607, sc6.L0(2131748468), null, sc6.L0(2131746787), sc6.L0(2131748596), R.drawable.msg2_battery, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b49;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b50 = 12;
        ku8 ku8Var115 = new ku8(608, sc6.L0(2131751153), null, sc6.L0(2131744506), R.drawable.input_smile, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b50;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var115.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b51 = 13;
        ku8 ku8Var116 = new ku8(609, sc6.L0(2131744061), "suggestAnimatedEmojiRow", sc6.L0(2131744506), sc6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b51;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b52 = 14;
        ku8 ku8Var117 = new ku8(610, sc6.L0(2131750792), "featuredStickersHeaderRow", sc6.L0(2131744506), sc6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b52;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b53 = 15;
        ku8 ku8Var118 = new ku8(611, sc6.L0(2131751307), null, sc6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b53;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        final byte b54 = 16;
        ku8 ku8Var119 = new ku8(700, sc6.L0(2131750648), null, R.drawable.msg2_folder, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b54;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var119.h = "tg://settings/folders";
        final byte b55 = 25;
        ku8 ku8Var120 = new ku8(701, sc6.L0(2131751673), "createFilterRow", sc6.L0(2131750648), R.drawable.msg2_folder, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b55;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var120.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            ku8Var5 = ku8Var120;
            ku8Var6 = ku8Var111;
            ku8Var7 = ku8Var113;
            final byte b56 = 6;
            ku8Var8 = ku8Var115;
            ku8Var9 = new ku8(800, sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: gu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b56;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            break;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            break;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            break;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            break;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            break;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            break;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            break;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            break;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            break;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            break;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var5 = ku8Var120;
            ku8Var6 = ku8Var111;
            ku8Var7 = ku8Var113;
            ku8Var8 = ku8Var115;
            ku8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b57 = 17;
            ku8Var10 = new ku8(801, sc6.L0(2131746719), sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: gu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b57;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            break;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            break;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            break;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            break;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            break;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            break;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            break;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            break;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            break;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            break;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b58 = 27;
            ku8Var11 = new ku8(802, sc6.L0(2131746728), sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: gu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b58;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            break;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            break;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            break;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            break;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            break;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            break;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            break;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            break;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            break;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            break;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            final byte b59 = 8;
            ku8Var12 = new ku8(803, sc6.L0(2131746685), sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: iu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b59;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            bq8 bq8Var = new bq8();
                            bq8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(bq8Var);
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
                            an8 an8Var = new an8(eVar2, 1, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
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
                            an8 an8Var2 = new an8(eVar2, 2, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
                            eVar2.presentFragment(new a71());
                            return;
                        case 28:
                            eVar2.presentFragment(new a71());
                            return;
                        default:
                            an8 an8Var3 = new an8(eVar2, 8, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (pdc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new vi6(i));
                    }
                }
            });
        } else {
            ku8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            final byte b60 = 18;
            ku8Var13 = new ku8(804, sc6.L0(2131746733), sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: iu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b60;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            bq8 bq8Var = new bq8();
                            bq8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(bq8Var);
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
                            an8 an8Var = new an8(eVar2, 1, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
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
                            an8 an8Var2 = new an8(eVar2, 2, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
                            eVar2.presentFragment(new a71());
                            return;
                        case 28:
                            eVar2.presentFragment(new a71());
                            return;
                        default:
                            an8 an8Var3 = new an8(eVar2, 8, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (pdc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new vi6(i));
                    }
                }
            });
        } else {
            ku8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b61 = 29;
            ku8Var14 = new ku8(805, sc6.L0(2131746683), sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: iu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b61;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            bq8 bq8Var = new bq8();
                            bq8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(bq8Var);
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
                            an8 an8Var = new an8(eVar2, 1, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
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
                            an8 an8Var2 = new an8(eVar2, 2, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
                            eVar2.presentFragment(new a71());
                            return;
                        case 28:
                            eVar2.presentFragment(new a71());
                            return;
                        default:
                            an8 an8Var3 = new an8(eVar2, 8, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (pdc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new vi6(i));
                    }
                }
            });
        } else {
            ku8Var14 = null;
        }
        ku8 ku8Var121 = F(currentAccount, 3) ? new ku8(806, sc6.L0(2131746713), sc6.L0(2131743876), R.drawable.msg_settings_premium, new ju8(eVar, (byte) 10)) : null;
        ku8 ku8Var122 = F(currentAccount, 4) ? new ku8(807, sc6.L0(2131746704), sc6.L0(2131743876), R.drawable.msg_settings_premium, new ju8(eVar, (byte) 21)) : null;
        ku8 ku8Var123 = F(currentAccount, 5) ? new ku8(808, sc6.L0(2131746697), sc6.L0(2131743876), R.drawable.msg_settings_premium, new bw1(eVar, (byte) 16)) : null;
        if (F(currentAccount, 9)) {
            final byte b62 = 8;
            ku8Var15 = new ku8(809, sc6.L0(2131746746), sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: fu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b62;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            ck9.o(0, eVar2);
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
                            eVar2.presentFragment(new hs(0));
                            break;
                        case 8:
                            an8 an8Var = new an8(eVar2, 9, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(3);
                            t96Var.Y(2);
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
                            eVar2.presentFragment(new v69());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            an8 an8Var2 = new an8(eVar2, 6, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
                            break;
                        case 19:
                            an8 an8Var3 = new an8(eVar2, 7, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            break;
                        case 20:
                            an8 an8Var4 = new an8(eVar2, 10, false);
                            an8Var4.G0();
                            eVar2.showDialog(an8Var4);
                            break;
                        case 21:
                            an8 an8Var5 = new an8(eVar2, 12, false);
                            an8Var5.G0();
                            eVar2.showDialog(an8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new t96());
                            break;
                        case 23:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Y(3);
                            break;
                        case 24:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Z(3);
                            t96Var3.Y(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(3);
                            t96Var4.Y(2);
                            break;
                        case 27:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Y(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(28700);
                            t96Var6.Y(16388);
                            break;
                    }
                }
            });
        } else {
            ku8Var15 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b63 = 18;
            ku8Var16 = new ku8(810, sc6.L0(2131746708), sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: fu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b63;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            ck9.o(0, eVar2);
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
                            eVar2.presentFragment(new hs(0));
                            break;
                        case 8:
                            an8 an8Var = new an8(eVar2, 9, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(3);
                            t96Var.Y(2);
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
                            eVar2.presentFragment(new v69());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            an8 an8Var2 = new an8(eVar2, 6, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
                            break;
                        case 19:
                            an8 an8Var3 = new an8(eVar2, 7, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            break;
                        case 20:
                            an8 an8Var4 = new an8(eVar2, 10, false);
                            an8Var4.G0();
                            eVar2.showDialog(an8Var4);
                            break;
                        case 21:
                            an8 an8Var5 = new an8(eVar2, 12, false);
                            an8Var5.G0();
                            eVar2.showDialog(an8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new t96());
                            break;
                        case 23:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Y(3);
                            break;
                        case 24:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Z(3);
                            t96Var3.Y(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(3);
                            t96Var4.Y(2);
                            break;
                        case 27:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Y(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(28700);
                            t96Var6.Y(16388);
                            break;
                    }
                }
            });
        } else {
            ku8Var16 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b64 = 19;
            ku8Var17 = new ku8(811, sc6.L0(2131746743), sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: fu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b64;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            ck9.o(0, eVar2);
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
                            eVar2.presentFragment(new hs(0));
                            break;
                        case 8:
                            an8 an8Var = new an8(eVar2, 9, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(3);
                            t96Var.Y(2);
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
                            eVar2.presentFragment(new v69());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            an8 an8Var2 = new an8(eVar2, 6, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
                            break;
                        case 19:
                            an8 an8Var3 = new an8(eVar2, 7, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            break;
                        case 20:
                            an8 an8Var4 = new an8(eVar2, 10, false);
                            an8Var4.G0();
                            eVar2.showDialog(an8Var4);
                            break;
                        case 21:
                            an8 an8Var5 = new an8(eVar2, 12, false);
                            an8Var5.G0();
                            eVar2.showDialog(an8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new t96());
                            break;
                        case 23:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Y(3);
                            break;
                        case 24:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Z(3);
                            t96Var3.Y(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(3);
                            t96Var4.Y(2);
                            break;
                        case 27:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Y(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(28700);
                            t96Var6.Y(16388);
                            break;
                    }
                }
            });
        } else {
            ku8Var17 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b65 = 20;
            ku8Var18 = new ku8(812, sc6.L0(2131746741), sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: fu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b65;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            ck9.o(0, eVar2);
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
                            eVar2.presentFragment(new hs(0));
                            break;
                        case 8:
                            an8 an8Var = new an8(eVar2, 9, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(3);
                            t96Var.Y(2);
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
                            eVar2.presentFragment(new v69());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            an8 an8Var2 = new an8(eVar2, 6, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
                            break;
                        case 19:
                            an8 an8Var3 = new an8(eVar2, 7, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            break;
                        case 20:
                            an8 an8Var4 = new an8(eVar2, 10, false);
                            an8Var4.G0();
                            eVar2.showDialog(an8Var4);
                            break;
                        case 21:
                            an8 an8Var5 = new an8(eVar2, 12, false);
                            an8Var5.G0();
                            eVar2.showDialog(an8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new t96());
                            break;
                        case 23:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Y(3);
                            break;
                        case 24:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Z(3);
                            t96Var3.Y(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(3);
                            t96Var4.Y(2);
                            break;
                        case 27:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Y(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(28700);
                            t96Var6.Y(16388);
                            break;
                    }
                }
            });
        } else {
            ku8Var18 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b66 = 21;
            ku8Var19 = new ku8(813, sc6.L0(2131746725), sc6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: fu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b66;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            ck9.o(0, eVar2);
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
                            eVar2.presentFragment(new hs(0));
                            break;
                        case 8:
                            an8 an8Var = new an8(eVar2, 9, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(3);
                            t96Var.Y(2);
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
                            eVar2.presentFragment(new v69());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            an8 an8Var2 = new an8(eVar2, 6, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
                            break;
                        case 19:
                            an8 an8Var3 = new an8(eVar2, 7, false);
                            an8Var3.G0();
                            eVar2.showDialog(an8Var3);
                            break;
                        case 20:
                            an8 an8Var4 = new an8(eVar2, 10, false);
                            an8Var4.G0();
                            eVar2.showDialog(an8Var4);
                            break;
                        case 21:
                            an8 an8Var5 = new an8(eVar2, 12, false);
                            an8Var5.G0();
                            eVar2.showDialog(an8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new t96());
                            break;
                        case 23:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Y(3);
                            break;
                        case 24:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Z(3);
                            t96Var3.Y(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(3);
                            t96Var4.Y(2);
                            break;
                        case 27:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Y(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(28700);
                            t96Var6.Y(16388);
                            break;
                    }
                }
            });
        } else {
            ku8Var19 = null;
        }
        final byte b67 = 22;
        ku8 ku8Var124 = new ku8(900, sc6.L0(2131746787), null, R.drawable.msg2_battery, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b67;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var124.h = "tg://settings/power-saving";
        final byte b68 = 23;
        ku8 ku8Var125 = new ku8(901, sc6.L0(2131748596), sc6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b68;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var125.h = "tg://settings/power-saving/stickers";
        final byte b69 = 24;
        ku8 ku8Var126 = new ku8(902, sc6.L0(2131748608), null, sc6.L0(2131746787), sc6.L0(2131748596), R.drawable.msg2_battery, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b69;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b70 = 26;
        ku8 ku8Var127 = new ku8(903, sc6.L0(2131748610), null, sc6.L0(2131746787), sc6.L0(2131748596), R.drawable.msg2_battery, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b70;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b71 = 27;
        ku8 ku8Var128 = new ku8(904, sc6.L0(2131748601), sc6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b71;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        ku8Var128.h = "tg://settings/power-saving/emoji";
        final byte b72 = 29;
        ku8 ku8Var129 = new ku8(905, sc6.L0(2131748608), null, sc6.L0(2131746787), sc6.L0(2131748601), R.drawable.msg2_battery, new Runnable() { // from class: fu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b72;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        ck9.o(0, eVar2);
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
                        eVar2.presentFragment(new hs(0));
                        break;
                    case 8:
                        an8 an8Var = new an8(eVar2, 9, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(3);
                        t96Var.Y(2);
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
                        eVar2.presentFragment(new v69());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        an8 an8Var2 = new an8(eVar2, 6, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
                        break;
                    case 19:
                        an8 an8Var3 = new an8(eVar2, 7, false);
                        an8Var3.G0();
                        eVar2.showDialog(an8Var3);
                        break;
                    case 20:
                        an8 an8Var4 = new an8(eVar2, 10, false);
                        an8Var4.G0();
                        eVar2.showDialog(an8Var4);
                        break;
                    case 21:
                        an8 an8Var5 = new an8(eVar2, 12, false);
                        an8Var5.G0();
                        eVar2.showDialog(an8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new t96());
                        break;
                    case 23:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Y(3);
                        break;
                    case 24:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Z(3);
                        t96Var3.Y(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(3);
                        t96Var4.Y(2);
                        break;
                    case 27:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Y(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(28700);
                        t96Var6.Y(16388);
                        break;
                }
            }
        });
        final byte b73 = 0;
        ku8 ku8Var130 = new ku8(906, sc6.L0(2131748607), null, sc6.L0(2131746787), sc6.L0(2131748601), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b73;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var131 = new ku8(907, sc6.L0(2131748610), null, sc6.L0(2131746787), sc6.L0(2131748601), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b74;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var132 = new ku8(908, sc6.L0(2131748602), sc6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b75;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var132.h = "tg://settings/power-saving/effects";
        final byte b76 = 3;
        ku8 ku8Var133 = new ku8(909, sc6.L0(2131748605), null, sc6.L0(2131746787), sc6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b76;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var133.h = "tg://settings/power-saving/background";
        final byte b77 = 4;
        ku8 ku8Var134 = new ku8(910, sc6.L0(2131748593), null, sc6.L0(2131746787), sc6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b77;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var135 = new ku8(911, sc6.L0(2131748597), null, sc6.L0(2131746787), sc6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b78;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        if (kha.o() >= 1) {
            final byte b79 = 7;
            ku8Var20 = new ku8(ep7.w5, sc6.L0(2131748604), null, sc6.L0(2131746787), sc6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: gu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b79;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            break;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            break;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            break;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            break;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            break;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            break;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            break;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            break;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            break;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            break;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var20 = null;
        }
        final byte b80 = 8;
        ku8 ku8Var136 = new ku8(912, sc6.L0(2131748598), null, sc6.L0(2131746787), sc6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b80;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8 ku8Var137 = new ku8(913, sc6.L0(2131748603), sc6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var137.h = "tg://settings/power-saving/call-animations";
        final byte b82 = 11;
        ku8 ku8Var138 = new ku8(ep7.q3, sc6.L0(2131748606), sc6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var138.h = "tg://settings/power-saving/videos";
        final byte b83 = 12;
        ku8 ku8Var139 = new ku8(ep7.p3, sc6.L0(2131748609), sc6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var139.h = "tg://settings/power-saving/gifs";
        final byte b84 = 13;
        ku8 ku8Var140 = new ku8(914, sc6.L0(2131748592), sc6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var140.h = "tg://settings/power-saving/transitions";
        final byte b85 = 14;
        ku8 ku8Var141 = new ku8(400, sc6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var141.h = "tg://settings/language";
        final byte b86 = 15;
        ku8 ku8Var142 = new ku8(405, sc6.L0(2131745047), sc6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b86;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var142.h = "tg://settings/language/show-button";
        if (ce7.s1(currentAccount).j4.r()) {
            final byte b87 = 16;
            ku8 ku8Var143 = new ku8(406, sc6.L0(2131751315), sc6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: gu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b87;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            t96 t96Var = new t96();
                            eVar2.presentFragment(t96Var);
                            t96Var.Z(28700);
                            t96Var.Y(8200);
                            break;
                        case 1:
                            t96 t96Var2 = new t96();
                            eVar2.presentFragment(t96Var2);
                            t96Var2.Z(28700);
                            t96Var2.Y(4112);
                            break;
                        case 2:
                            t96 t96Var3 = new t96();
                            eVar2.presentFragment(t96Var3);
                            t96Var3.Y(360928);
                            break;
                        case 3:
                            t96 t96Var4 = new t96();
                            eVar2.presentFragment(t96Var4);
                            t96Var4.Z(360928);
                            t96Var4.Y(32);
                            break;
                        case 4:
                            t96 t96Var5 = new t96();
                            eVar2.presentFragment(t96Var5);
                            t96Var5.Z(360928);
                            t96Var5.Y(64);
                            break;
                        case 5:
                            t96 t96Var6 = new t96();
                            eVar2.presentFragment(t96Var6);
                            t96Var6.Z(360928);
                            t96Var6.Y(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            t96 t96Var7 = new t96();
                            eVar2.presentFragment(t96Var7);
                            t96Var7.Z(360928);
                            t96Var7.Y(256);
                            break;
                        case 8:
                            t96 t96Var8 = new t96();
                            eVar2.presentFragment(t96Var8);
                            t96Var8.Z(360928);
                            t96Var8.Y(32768);
                            break;
                        case 9:
                            t96 t96Var9 = new t96();
                            eVar2.presentFragment(t96Var9);
                            t96Var9.Y(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            t96 t96Var10 = new t96();
                            eVar2.presentFragment(t96Var10);
                            t96Var10.Y(1024);
                            break;
                        case 12:
                            t96 t96Var11 = new t96();
                            eVar2.presentFragment(t96Var11);
                            t96Var11.Y(2048);
                            break;
                        case 13:
                            t96 t96Var12 = new t96();
                            eVar2.presentFragment(t96Var12);
                            while (true) {
                                ArrayList arrayList = t96Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((n96) arrayList.get(i)).f) {
                                    t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                            an8 an8Var = new an8(eVar2, 0, false);
                            an8Var.G0();
                            eVar2.showDialog(an8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.l0());
                            break;
                        case 27:
                            an8 an8Var2 = new an8(eVar2, 11, false);
                            an8Var2.G0();
                            eVar2.showDialog(an8Var2);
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
            ku8Var143.h = "tg://settings/language/do-not-translate";
            ku8Var41 = ku8Var143;
        }
        final byte b88 = 18;
        ku8 ku8Var144 = new ku8(402, sc6.L0(2131753971), sc6.L0(2131745199), R.drawable.msg2_help, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b88;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var144.h = "tg://settings/ask-question";
        final byte b89 = 19;
        ku8 ku8Var145 = new ku8(403, sc6.L0(2131743887), sc6.L0(2131745199), R.drawable.msg2_help, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b89;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var145.h = "tg://settings/faq";
        final byte b90 = 20;
        ku8 ku8Var146 = new ku8(404, sc6.L0(2131746504), sc6.L0(2131745199), R.drawable.msg2_help, new Runnable() { // from class: gu8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b90;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        t96 t96Var = new t96();
                        eVar2.presentFragment(t96Var);
                        t96Var.Z(28700);
                        t96Var.Y(8200);
                        break;
                    case 1:
                        t96 t96Var2 = new t96();
                        eVar2.presentFragment(t96Var2);
                        t96Var2.Z(28700);
                        t96Var2.Y(4112);
                        break;
                    case 2:
                        t96 t96Var3 = new t96();
                        eVar2.presentFragment(t96Var3);
                        t96Var3.Y(360928);
                        break;
                    case 3:
                        t96 t96Var4 = new t96();
                        eVar2.presentFragment(t96Var4);
                        t96Var4.Z(360928);
                        t96Var4.Y(32);
                        break;
                    case 4:
                        t96 t96Var5 = new t96();
                        eVar2.presentFragment(t96Var5);
                        t96Var5.Z(360928);
                        t96Var5.Y(64);
                        break;
                    case 5:
                        t96 t96Var6 = new t96();
                        eVar2.presentFragment(t96Var6);
                        t96Var6.Z(360928);
                        t96Var6.Y(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        t96 t96Var7 = new t96();
                        eVar2.presentFragment(t96Var7);
                        t96Var7.Z(360928);
                        t96Var7.Y(256);
                        break;
                    case 8:
                        t96 t96Var8 = new t96();
                        eVar2.presentFragment(t96Var8);
                        t96Var8.Z(360928);
                        t96Var8.Y(32768);
                        break;
                    case 9:
                        t96 t96Var9 = new t96();
                        eVar2.presentFragment(t96Var9);
                        t96Var9.Y(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        t96 t96Var10 = new t96();
                        eVar2.presentFragment(t96Var10);
                        t96Var10.Y(1024);
                        break;
                    case 12:
                        t96 t96Var11 = new t96();
                        eVar2.presentFragment(t96Var11);
                        t96Var11.Y(2048);
                        break;
                    case 13:
                        t96 t96Var12 = new t96();
                        eVar2.presentFragment(t96Var12);
                        while (true) {
                            ArrayList arrayList = t96Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((n96) arrayList.get(i)).f) {
                                t96Var12.b.i1(new vg(t96Var12, i, (byte) 11), 700, true);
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
                        an8 an8Var = new an8(eVar2, 0, false);
                        an8Var.G0();
                        eVar2.showDialog(an8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), sc6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.l0());
                        break;
                    case 27:
                        an8 an8Var2 = new an8(eVar2, 11, false);
                        an8Var2.G0();
                        eVar2.showDialog(an8Var2);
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
        ku8Var146.h = "tg://settings/privacy-policy";
        return new ku8[]{ku8Var21, ku8Var22, ku8Var23, ku8Var24, ku8Var25, ku8Var26, ku8Var27, ku8Var28, ku8Var29, ku8Var30, ku8Var31, ku8Var32, ku8Var33, ku8Var34, ku8Var35, ku8Var36, ku8Var37, ku8Var, ku8Var39, ku8Var40, ku8Var2, ku8Var42, ku8Var43, ku8Var44, ku8Var45, ku8Var46, ku8Var47, ku8Var48, ku8Var49, ku8Var50, ku8Var3, ku8Var4, ku8Var52, ku8Var53, ku8Var54, ku8Var55, ku8Var56, ku8Var57, ku8Var58, ku8Var59, ku8Var60, ku8Var61, ku8Var62, ku8Var63, ku8Var64, ku8Var65, ku8Var66, ku8Var67, ku8Var68, ku8Var69, ku8Var70, ku8Var71, ku8Var72, ku8Var73, ku8Var74, ku8Var75, ku8Var76, ku8Var77, ku8Var78, ku8Var79, ku8Var80, ku8Var81, ku8Var82, ku8Var83, ku8Var84, ku8Var85, ku8Var86, ku8Var87, ku8Var88, ku8Var89, ku8Var90, ku8Var91, ku8Var92, ku8Var93, ku8Var94, ku8Var95, ku8Var96, ku8Var97, ku8Var98, ku8Var99, ku8Var100, ku8Var101, ku8Var102, ku8Var103, ku8Var104, ku8Var105, ku8Var106, ku8Var107, ku8Var108, ku8Var109, ku8Var110, ku8Var6, ku8Var112, ku8Var7, ku8Var114, ku8Var8, ku8Var116, ku8Var117, ku8Var118, ku8Var119, ku8Var5, ku8Var9, ku8Var10, ku8Var11, ku8Var12, ku8Var13, ku8Var14, ku8Var121, ku8Var122, ku8Var123, ku8Var15, ku8Var16, ku8Var17, ku8Var18, ku8Var19, ku8Var124, ku8Var125, ku8Var126, ku8Var127, ku8Var128, ku8Var129, ku8Var130, ku8Var131, ku8Var132, ku8Var133, ku8Var134, ku8Var135, ku8Var20, ku8Var136, ku8Var137, ku8Var138, ku8Var139, ku8Var140, ku8Var141, ku8Var142, ku8Var41, ku8Var144, ku8Var145, ku8Var146};
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 0;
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
            me4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof ku8) {
                ((ku8) obj2).g = i;
            } else if (obj2 instanceof pd7) {
                ((pd7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ce7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = ce7.s1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(ce7.s1(i).i2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = sc6.M0(2131743885, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new t25(this, (byte) 22));
    }

    public final void I(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            dp3 dp3Var = Utilities.g;
            wp8 wp8Var = new wp8(this, str, (byte) 18);
            this.y = wp8Var;
            dp3Var.d(wp8Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(sc6.M0(2131745197, null));
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        f();
    }

    public final void J() {
        String[] strArr;
        ku8 ku8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            ku8[] ku8VarArr = this.c;
            if (i >= ku8VarArr.length) {
                break;
            }
            ku8 ku8Var2 = ku8VarArr[i];
            if (ku8Var2 != null) {
                hashMap.put(Integer.valueOf(ku8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ce7.e1().getStringSet("settingsSearchRecent2", null);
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
                        pd7 pd7Var = new pd7(readString, strArr, serializedData.readString(false));
                        pd7Var.d = readInt32;
                        arrayList.add(pd7Var);
                    } else if (readInt322 == 1 && (ku8Var = (ku8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        ku8Var.g = readInt32;
                        arrayList.add(ku8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new sn7(this, (byte) 10));
    }

    @Override // r99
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

    @Override // r99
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

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((m65) view).setText(sc6.M0(2131745202, null));
                return;
            } else {
                if (i2 == 2) {
                    ((kg5) view).setText(sc6.M0(2131745189, null));
                    return;
                }
                return;
            }
        }
        rea reaVar = (rea) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int k = ks2.k(1, i, arrayList);
                reaVar.a((CharSequence) this.n.get(this.r.size() + k), ((pd7) this.s.get(k)).b, true, k < this.r.size() - 1);
                return;
            } else {
                ku8 ku8Var = (ku8) arrayList.get(i);
                ku8 ku8Var2 = i > 0 ? (ku8) this.r.get(i - 1) : null;
                reaVar.b((CharSequence) this.n.get(i), ku8Var.d, (ku8Var2 == null || ku8Var2.e != ku8Var.e) ? ku8Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int k2 = ks2.k(1, i, arrayList2);
            pd7 pd7Var = (pd7) this.d.get(k2);
            reaVar.a(pd7Var.a, pd7Var.b, true, k2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof ku8) {
            ku8 ku8Var3 = (ku8) obj;
            reaVar.a(ku8Var3.a, ku8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof pd7) {
            pd7 pd7Var2 = (pd7) obj;
            reaVar.a(pd7Var2.a, pd7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View kg5Var = i != 0 ? i != 1 ? new kg5(context, 16) : new m65(context, null) : new rea(context);
        kg5Var.setLayoutParams(new z99(-1, -2));
        return new v89(kg5Var);
    }
}
