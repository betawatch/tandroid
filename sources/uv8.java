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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class uv8 extends qa9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public tv8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public er8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public uv8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (!ef7.s1(i).M3() || wec.h(i).p()) {
            return i2 == -1 || ef7.s1(i).E0.get(i2, -1) != -1;
        }
        return false;
    }

    public static tv8[] H(final e eVar) {
        tv8 tv8Var;
        tv8 tv8Var2;
        tv8 tv8Var3;
        tv8 tv8Var4;
        tv8 tv8Var5;
        tv8 tv8Var6;
        tv8 tv8Var7;
        tv8 tv8Var8;
        tv8 tv8Var9;
        tv8 tv8Var10;
        tv8 tv8Var11;
        tv8 tv8Var12;
        tv8 tv8Var13;
        tv8 tv8Var14;
        tv8 tv8Var15;
        tv8 tv8Var16;
        tv8 tv8Var17;
        tv8 tv8Var18;
        tv8 tv8Var19;
        tv8 tv8Var20;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b = 17;
        tv8 tv8Var21 = new tv8(500, xd6.L0(2131751221), 0, new er8(eVar, eVar.getResourceProvider(), b));
        final byte b2 = 28;
        tv8 tv8Var22 = new tv8(501, xd6.L0(2131752510), 0, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b3) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var22.h = "tg://settings/edit/change-number";
        final byte b3 = 10;
        tv8 tv8Var23 = new tv8(502, xd6.L0(2131754461), 0, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b4) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var23.h = "tg://settings/edit/add-account";
        final byte b4 = 21;
        tv8 tv8Var24 = new tv8(1, xd6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var24.h = "tg://settings/notifications";
        tv8 tv8Var25 = new tv8(2, xd6.L0(2131747597), xd6.L0(2131747641), R.drawable.msg_notifications, new sv8(eVar, (byte) 3));
        tv8Var25.h = "tg://settings/notifications/private-chats";
        tv8 tv8Var26 = new tv8(3, xd6.L0(2131747626), xd6.L0(2131747641), R.drawable.msg_notifications, new sv8(eVar, (byte) 15));
        tv8Var26.h = "tg://settings/notifications/groups";
        tv8 tv8Var27 = new tv8(4, xd6.L0(2131747640), xd6.L0(2131747641), R.drawable.msg_notifications, new bw1(eVar, (byte) 11));
        tv8Var27.h = "tg://settings/notifications/channels";
        tv8 tv8Var28 = new tv8(5, xd6.L0(2131742923), "callsSectionRow", xd6.L0(2131747641), R.drawable.msg_notifications, new bw1(eVar, (byte) 23));
        final byte b5 = 5;
        tv8 tv8Var29 = new tv8(6, xd6.L0(2131753718), "badgeNumberSection", xd6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                e eVar2 = eVar;
                switch (b6) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8 tv8Var30 = new tv8(7, xd6.L0(2131748965), "inappSectionRow", xd6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b;
                e eVar2 = eVar;
                switch (b6) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8 tv8Var31 = new tv8(8, xd6.L0(2131751747), "contactJoinedRow", xd6.L0(2131747641), R.drawable.msg_notifications, new bw1(eVar, (byte) 27));
        tv8Var31.h = "tg://settings/notifications/new-contacts";
        final byte b6 = 28;
        tv8 tv8Var32 = new tv8(9, xd6.L0(2131746947), "pinnedMessageRow", xd6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var32.h = "tg://settings/notifications/pinned-messages";
        tv8 tv8Var33 = new tv8(10, xd6.L0(2131745831), "resetNotificationsRow", xd6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var33.h = "tg://settings/notifications/reset";
        tv8 tv8Var34 = new tv8(11, xd6.L0(2131747595), "notificationsServiceRow", xd6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8 tv8Var35 = new tv8(12, xd6.L0(2131747594), "notificationsServiceConnectionRow", xd6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b7;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8 tv8Var36 = new tv8(13, xd6.L0(2131745994), "repeatRow", xd6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b8;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8 tv8Var37 = new tv8(100, xd6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b9;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var37.h = "tg://settings/privacy";
        final byte b10 = 25;
        tv8 tv8Var38 = new tv8(lq7.t1, xd6.L0(2131743585), xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b10;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var38.h = "tg://settings/privacy/2sv";
        final byte b11 = 0;
        tv8 tv8Var39 = new tv8(lq7.H1, xd6.L0(2131753835), xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: qv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b12) {
                    case 0:
                        if (wec.h(i).q0 >= 0) {
                            eVar2.presentFragment(new w60());
                            break;
                        }
                        break;
                    default:
                        if (!wec.h(i).p()) {
                            e31 b0 = e31.b0(eVar2);
                            b0.getClass();
                            d21 d21Var = new d21(b0.X(), null);
                            byte b13 = 0;
                            d21Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = xd6.M0(2131746476, null);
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
        tv8Var39.h = "tg://settings/privacy/auto-delete";
        final byte b12 = 26;
        tv8 tv8Var40 = new tv8(lq7.s1, xd6.L0(2131747376), xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var40.h = "tg://settings/privacy/passcode";
        tv8 tv8Var41 = null;
        if (qia.i1) {
            tv8Var = tv8Var38;
            final byte b13 = 29;
            tv8Var2 = new tv8(lq7.I1, xd6.L0(2131751159), "emailLoginRow", xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: pv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b13;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b32) {
                        case 0:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(28700);
                            wa6Var.Z(8200);
                            break;
                        case 1:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.a0(28700);
                            wa6Var2.Z(4112);
                            break;
                        case 2:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.Z(360928);
                            break;
                        case 3:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(360928);
                            wa6Var4.Z(32);
                            break;
                        case 4:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.a0(360928);
                            wa6Var5.Z(64);
                            break;
                        case 5:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(360928);
                            wa6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            wa6 wa6Var7 = new wa6();
                            eVar2.presentFragment(wa6Var7);
                            wa6Var7.a0(360928);
                            wa6Var7.Z(256);
                            break;
                        case 8:
                            wa6 wa6Var8 = new wa6();
                            eVar2.presentFragment(wa6Var8);
                            wa6Var8.a0(360928);
                            wa6Var8.Z(32768);
                            break;
                        case 9:
                            wa6 wa6Var9 = new wa6();
                            eVar2.presentFragment(wa6Var9);
                            wa6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            wa6 wa6Var10 = new wa6();
                            eVar2.presentFragment(wa6Var10);
                            wa6Var10.Z(1024);
                            break;
                        case 12:
                            wa6 wa6Var11 = new wa6();
                            eVar2.presentFragment(wa6Var11);
                            wa6Var11.Z(2048);
                            break;
                        case 13:
                            wa6 wa6Var12 = new wa6();
                            eVar2.presentFragment(wa6Var12);
                            while (true) {
                                ArrayList arrayList = wa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((qa6) arrayList.get(i)).f) {
                                    wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                            io8 io8Var = new io8(eVar2, 0, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jj.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            io8 io8Var2 = new io8(eVar2, 11, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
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
            tv8Var2.h = "tg://settings/privacy/login-email";
        } else {
            tv8Var = tv8Var38;
            tv8Var2 = null;
        }
        final byte b14 = 0;
        tv8 tv8Var42 = new tv8(101, xd6.L0(2131753666), xd6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var42.h = "tg://settings/privacy/blocked";
        final byte b15 = 1;
        tv8 tv8Var43 = new tv8(lq7.u1, xd6.L0(2131745271), R.drawable.msg2_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var43.h = "tg://settings/devices";
        final byte b16 = 2;
        tv8 tv8Var44 = new tv8(lq7.p1, xd6.L0(2131746511), xd6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var44.h = "tg://settings/privacy/phone-number/";
        final byte b17 = 3;
        tv8 tv8Var45 = new tv8(lq7.m1, xd6.L0(2131746536), xd6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b17;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var45.h = "tg://settings/privacy/last-seen";
        final byte b18 = 4;
        tv8 tv8Var46 = new tv8(lq7.n1, xd6.L0(2131746498), xd6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var46.h = "tg://settings/privacy/profile-photos";
        final byte b19 = 5;
        tv8 tv8Var47 = new tv8(lq7.o1, xd6.L0(2131746558), xd6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b19;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var47.h = "tg://settings/privacy/forwards";
        final byte b20 = 6;
        tv8 tv8Var48 = new tv8(lq7.F1, xd6.L0(2131746521), xd6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var48.h = "tg://settings/privacy/calls/p2p";
        final byte b21 = 7;
        tv8 tv8Var49 = new tv8(lq7.q1, xd6.L0(2131752569), xd6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var49.h = "tg://settings/privacy/calls";
        final byte b22 = 9;
        tv8 tv8Var50 = new tv8(lq7.r1, xd6.L0(2131746538), xd6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var50.h = "tg://settings/privacy/invites";
        final byte b23 = 1;
        tv8 tv8Var51 = new tv8(lq7.G1, xd6.L0(2131746479), xd6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: qv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b23;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b122) {
                    case 0:
                        if (wec.h(i).q0 >= 0) {
                            eVar2.presentFragment(new w60());
                            break;
                        }
                        break;
                    default:
                        if (!wec.h(i).p()) {
                            e31 b0 = e31.b0(eVar2);
                            b0.getClass();
                            d21 d21Var = new d21(b0.X(), null);
                            byte b132 = 0;
                            d21Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = xd6.M0(2131746476, null);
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
        tv8Var51.h = "tg://settings/privacy/voice";
        if (ef7.s1(currentAccount).l4.U0.f()) {
            tv8Var3 = tv8Var51;
            final byte b24 = 11;
            tv8Var4 = new tv8(121, xd6.L0(2131754156), "newChatsRow", xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: rv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b24;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b42) {
                        case 0:
                            jr8 jr8Var = new jr8();
                            jr8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(jr8Var);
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
                            io8 io8Var = new io8(eVar2, 1, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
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
                            io8 io8Var2 = new io8(eVar2, 2, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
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
                            io8 io8Var3 = new io8(eVar2, 8, false);
                            io8Var3.G0();
                            eVar2.showDialog(io8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (wec.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new ak6(i));
                    }
                }
            });
            tv8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            tv8Var3 = tv8Var51;
            tv8Var4 = null;
        }
        final byte b25 = 12;
        tv8 tv8Var52 = new tv8(lq7.w1, xd6.L0(2131751553), "deleteAccountRow", xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var52.h = "tg://settings/privacy/self-destruct";
        final byte b26 = 13;
        tv8 tv8Var53 = new tv8(lq7.x1, xd6.L0(2131746518), "paymentsClearRow", xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var53.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b27 = 14;
        tv8 tv8Var54 = new tv8(lq7.y1, xd6.L0(2131742461), xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var54.h = "tg://settings/privacy/active-websites";
        final byte b28 = 15;
        tv8 tv8Var55 = new tv8(lq7.z1, xd6.L0(2131743941), "contactsDeleteRow", xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var55.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b29 = 16;
        tv8 tv8Var56 = new tv8(lq7.A1, xd6.L0(2131743943), "contactsSyncRow", xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b29;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var56.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b30 = 17;
        tv8 tv8Var57 = new tv8(lq7.B1, xd6.L0(2131744057), "contactsSuggestRow", xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b30;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var57.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b31 = 19;
        tv8 tv8Var58 = new tv8(lq7.C1, xd6.L0(2131748435), "secretMapRow", xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var58.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b32 = 20;
        tv8 tv8Var59 = new tv8(lq7.D1, xd6.L0(2131745404), "secretWebpageRow", xd6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var59.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b33 = 22;
        tv8 tv8Var60 = new tv8(lq7.E1, xd6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var60.h = "tg://settings/devices";
        final byte b34 = 23;
        tv8 tv8Var61 = new tv8(121, xd6.L0(2131743853), "terminateAllSessionsRow", xd6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var61.h = "tg://settings/devices/terminate-sessions";
        final byte b35 = 24;
        tv8 tv8Var62 = new tv8(lq7.F1, xd6.L0(2131748663), xd6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var62.h = "tg://settings/devices/link-desktop";
        final byte b36 = 25;
        tv8 tv8Var63 = new tv8(lq7.d3, xd6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var63.h = "tg://settings/privacy/data-settings";
        final byte b37 = 26;
        tv8 tv8Var64 = new tv8(lq7.e3, xd6.L0(2131751633), "usageSectionRow", xd6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        final byte b38 = 27;
        tv8 tv8Var65 = new tv8(lq7.f3, xd6.L0(2131744465), xd6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8Var65.h = "tg://settings/data/storage";
        final byte b39 = 28;
        tv8 tv8Var66 = new tv8(203, xd6.L0(2131748806), "keepMediaRow", xd6.L0(2131751634), xd6.L0(2131744465), R.drawable.msg2_data, new Runnable() { // from class: rv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        jr8 jr8Var = new jr8();
                        jr8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(jr8Var);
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
                        io8 io8Var = new io8(eVar2, 1, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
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
                        io8 io8Var2 = new io8(eVar2, 2, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
                        io8 io8Var3 = new io8(eVar2, 8, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (wec.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ak6(i));
                }
            }
        });
        tv8 tv8Var67 = new tv8(lq7.h3, xd6.L0(2131752032), "cacheRow", xd6.L0(2131751634), xd6.L0(2131744465), R.drawable.msg2_data, new sv8(eVar, (byte) 0));
        tv8 tv8Var68 = new tv8(lq7.i3, xd6.L0(2131748520), "databaseRow", xd6.L0(2131751634), xd6.L0(2131744465), R.drawable.msg2_data, new sv8(eVar, (byte) 1));
        tv8 tv8Var69 = new tv8(lq7.j3, xd6.L0(2131748044), xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 2));
        tv8Var69.h = "tg://settings/data/usage";
        tv8 tv8Var70 = new tv8(lq7.k3, xd6.L0(2131753752), "mediaDownloadSectionRow", xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 4));
        tv8 tv8Var71 = new tv8(lq7.l3, xd6.L0(2131742434), xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 5));
        tv8 tv8Var72 = new tv8(lq7.m3, xd6.L0(2131742436), xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 6));
        tv8 tv8Var73 = new tv8(210, xd6.L0(2131742435), xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 7));
        tv8 tv8Var74 = new tv8(lq7.n3, xd6.L0(2131745830), "resetDownloadRow", xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 8));
        tv8Var74.h = "tg://settings/data/auto-download/reset";
        tv8 tv8Var75 = new tv8(lq7.r3, xd6.L0(2131744083), "streamSectionRow", xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 9));
        tv8 tv8Var76 = new tv8(lq7.s3, xd6.L0(2131751101), "enableStreamRow", xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 11));
        tv8 tv8Var77 = new tv8(lq7.t3, xd6.L0(2131752569), "callsSectionRow", xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 12));
        tv8 tv8Var78 = new tv8(lq7.u3, xd6.L0(2131742873), "useLessDataForCallsRow", xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 13));
        tv8Var78.h = "tg://settings/data/use-less-data";
        tv8 tv8Var79 = new tv8(lq7.v3, xd6.L0(2131742902), "quickRepliesRow", xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 14));
        tv8 tv8Var80 = new tv8(lq7.w3, xd6.L0(2131746320), xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 16));
        tv8Var80.h = "tg://settings/data/proxy";
        tv8 tv8Var81 = new tv8(lq7.v1, xd6.L0(2131746562), "clearDraftsRow", xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 17));
        tv8Var81.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        tv8 tv8Var82 = new tv8(lq7.y3, xd6.L0(2131745649), "saveToGallerySectionRow", xd6.L0(2131751634), R.drawable.msg2_data, new sv8(eVar, (byte) 18));
        tv8 tv8Var83 = new tv8(lq7.z3, xd6.L0(2131745639), "saveToGalleryPeerRow", xd6.L0(2131751634), xd6.L0(2131745649), R.drawable.msg2_data, new sv8(eVar, (byte) 19));
        tv8Var83.h = "tg://settings/data/save-to-photos/chats";
        tv8 tv8Var84 = new tv8(lq7.A3, xd6.L0(2131745646), "saveToGalleryGroupsRow", xd6.L0(2131751634), xd6.L0(2131745649), R.drawable.msg2_data, new sv8(eVar, (byte) 20));
        tv8Var84.h = "tg://settings/data/save-to-photos/groups";
        tv8 tv8Var85 = new tv8(lq7.B3, xd6.L0(2131745648), "saveToGalleryChannelsRow", xd6.L0(2131751634), xd6.L0(2131745649), R.drawable.msg2_data, new bw1(eVar, (byte) 6));
        tv8Var85.h = "tg://settings/data/save-to-photos/channels";
        tv8 tv8Var86 = new tv8(lq7.W4, xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 7));
        tv8Var86.h = "tg://settings/appearance/themes";
        tv8 tv8Var87 = new tv8(lq7.X4, xd6.L0(2131743836), "textSizeHeaderRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 8));
        tv8Var87.h = "tg://settings/appearance/text-size";
        tv8 tv8Var88 = new tv8(lq7.Y4, xd6.L0(2131752523), xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 9));
        tv8Var88.h = "tg://settings/appearance/wallpapers";
        tv8 tv8Var89 = new tv8(lq7.Z4, xd6.L0(2131745258), null, xd6.L0(2131752167), xd6.L0(2131752201), R.drawable.msg2_discussion, new bw1(eVar, (byte) 10));
        tv8 tv8Var90 = new tv8(lq7.a5, xd6.L0(2131745827), "resetRow", xd6.L0(2131752167), xd6.L0(2131752201), R.drawable.msg2_discussion, new bw1(eVar, (byte) 12));
        tv8 tv8Var91 = new tv8(lq7.c5, xd6.L0(2131751968), "themeHeaderRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 13));
        tv8 tv8Var92 = new tv8(lq7.p5, xd6.L0(2131752851), null, xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 14));
        tv8 tv8Var93 = new tv8(lq7.q5, xd6.L0(2131751669), "createNewThemeRow", xd6.L0(2131752167), xd6.L0(2131752851), R.drawable.msg2_discussion, new bw1(eVar, (byte) 15));
        tv8Var93.h = "tg://settings/appearance/themes/create";
        tv8 tv8Var94 = new tv8(lq7.r5, xd6.L0(2131752813), "bubbleRadiusHeaderRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 17));
        tv8Var94.h = "tg://settings/appearance/message-corners";
        tv8 tv8Var95 = new tv8(lq7.s5, xd6.L0(2131752182), "chatListHeaderRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 18));
        tv8 tv8Var96 = new tv8(lq7.t5, xd6.L0(2131752179), "swipeGestureHeaderRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 19));
        tv8 tv8Var97 = new tv8(lq7.u5, xd6.L0(2131754225), "appIconHeaderRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 20));
        tv8Var97.h = "tg://settings/appearance/app-icon";
        tv8 tv8Var98 = new tv8(lq7.b5, xd6.L0(2131753769), xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 21));
        tv8 tv8Var99 = new tv8(lq7.y5, xd6.L0(2131747972), "nextMediaTapRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 22));
        tv8Var99.h = "tg://settings/appearance/tap-for-next-media";
        tv8 tv8Var100 = new tv8(lq7.x5, xd6.L0(2131746146), "raiseToListenRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 24));
        tv8Var100.h = "tg://settings/data/raise-to-listen";
        tv8 tv8Var101 = new tv8(lq7.g5, xd6.L0(2131746144), "raiseToSpeakRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 25));
        tv8Var101.h = "tg://settings/data/raise-to-speak";
        tv8 tv8Var102 = new tv8(lq7.w5, xd6.L0(2131747151), "pauseOnMediaRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 26));
        tv8Var102.h = "tg://settings/data/pause-music";
        tv8 tv8Var103 = new tv8(lq7.v5, xd6.L0(2131748185), "bluetoothScoRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 28));
        tv8 tv8Var104 = new tv8(lq7.e5, xd6.L0(2131751395), "directShareRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new bw1(eVar, (byte) 29));
        final byte b40 = 0;
        tv8 tv8Var105 = new tv8(lq7.h5, xd6.L0(2131745352), "sendByEnterRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b40;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b41 = 1;
        tv8 tv8Var106 = new tv8(lq7.o5, xd6.L0(2131751324), "distanceRow", xd6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b41;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b42 = 2;
        tv8 tv8Var107 = new tv8(600, xd6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b42;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var107.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b43 = 3;
        tv8 tv8Var108 = new tv8(601, xd6.L0(2131744047), "suggestRow", xd6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b43;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b44 = 4;
        tv8 tv8Var109 = new tv8(602, xd6.L0(2131750790), "featuredStickersHeaderRow", xd6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b44;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b45 = 6;
        tv8 tv8Var110 = new tv8(603, xd6.L0(2131748425), null, xd6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b45;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b46 = 7;
        tv8 tv8Var111 = new tv8(604, xd6.L0(2131754113), null, xd6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b46;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var111.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b47 = 9;
        tv8 tv8Var112 = new tv8(605, xd6.L0(2131754118), null, xd6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b47;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b48 = 10;
        tv8 tv8Var113 = new tv8(606, xd6.L0(2131748780), "largeEmojiRow", xd6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b48;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var113.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b49 = 11;
        tv8 tv8Var114 = new tv8(607, xd6.L0(2131748468), null, xd6.L0(2131746787), xd6.L0(2131748596), R.drawable.msg2_battery, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b49;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b50 = 12;
        tv8 tv8Var115 = new tv8(608, xd6.L0(2131751153), null, xd6.L0(2131744506), R.drawable.input_smile, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b50;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var115.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b51 = 13;
        tv8 tv8Var116 = new tv8(609, xd6.L0(2131744061), "suggestAnimatedEmojiRow", xd6.L0(2131744506), xd6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b51;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b52 = 14;
        tv8 tv8Var117 = new tv8(610, xd6.L0(2131750792), "featuredStickersHeaderRow", xd6.L0(2131744506), xd6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b52;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b53 = 15;
        tv8 tv8Var118 = new tv8(611, xd6.L0(2131751307), null, xd6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b53;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        final byte b54 = 16;
        tv8 tv8Var119 = new tv8(700, xd6.L0(2131750648), null, R.drawable.msg2_folder, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b54;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var119.h = "tg://settings/folders";
        final byte b55 = 25;
        tv8 tv8Var120 = new tv8(701, xd6.L0(2131751673), "createFilterRow", xd6.L0(2131750648), R.drawable.msg2_folder, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b55;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var120.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            tv8Var5 = tv8Var120;
            tv8Var6 = tv8Var111;
            tv8Var7 = tv8Var113;
            final byte b56 = 6;
            tv8Var8 = tv8Var115;
            tv8Var9 = new tv8(800, xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: pv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b56;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(28700);
                            wa6Var.Z(8200);
                            break;
                        case 1:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.a0(28700);
                            wa6Var2.Z(4112);
                            break;
                        case 2:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.Z(360928);
                            break;
                        case 3:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(360928);
                            wa6Var4.Z(32);
                            break;
                        case 4:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.a0(360928);
                            wa6Var5.Z(64);
                            break;
                        case 5:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(360928);
                            wa6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            wa6 wa6Var7 = new wa6();
                            eVar2.presentFragment(wa6Var7);
                            wa6Var7.a0(360928);
                            wa6Var7.Z(256);
                            break;
                        case 8:
                            wa6 wa6Var8 = new wa6();
                            eVar2.presentFragment(wa6Var8);
                            wa6Var8.a0(360928);
                            wa6Var8.Z(32768);
                            break;
                        case 9:
                            wa6 wa6Var9 = new wa6();
                            eVar2.presentFragment(wa6Var9);
                            wa6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            wa6 wa6Var10 = new wa6();
                            eVar2.presentFragment(wa6Var10);
                            wa6Var10.Z(1024);
                            break;
                        case 12:
                            wa6 wa6Var11 = new wa6();
                            eVar2.presentFragment(wa6Var11);
                            wa6Var11.Z(2048);
                            break;
                        case 13:
                            wa6 wa6Var12 = new wa6();
                            eVar2.presentFragment(wa6Var12);
                            while (true) {
                                ArrayList arrayList = wa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((qa6) arrayList.get(i)).f) {
                                    wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                            io8 io8Var = new io8(eVar2, 0, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jj.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            io8 io8Var2 = new io8(eVar2, 11, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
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
            tv8Var5 = tv8Var120;
            tv8Var6 = tv8Var111;
            tv8Var7 = tv8Var113;
            tv8Var8 = tv8Var115;
            tv8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b57 = 17;
            tv8Var10 = new tv8(801, xd6.L0(2131746719), xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: pv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b57;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(28700);
                            wa6Var.Z(8200);
                            break;
                        case 1:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.a0(28700);
                            wa6Var2.Z(4112);
                            break;
                        case 2:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.Z(360928);
                            break;
                        case 3:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(360928);
                            wa6Var4.Z(32);
                            break;
                        case 4:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.a0(360928);
                            wa6Var5.Z(64);
                            break;
                        case 5:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(360928);
                            wa6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            wa6 wa6Var7 = new wa6();
                            eVar2.presentFragment(wa6Var7);
                            wa6Var7.a0(360928);
                            wa6Var7.Z(256);
                            break;
                        case 8:
                            wa6 wa6Var8 = new wa6();
                            eVar2.presentFragment(wa6Var8);
                            wa6Var8.a0(360928);
                            wa6Var8.Z(32768);
                            break;
                        case 9:
                            wa6 wa6Var9 = new wa6();
                            eVar2.presentFragment(wa6Var9);
                            wa6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            wa6 wa6Var10 = new wa6();
                            eVar2.presentFragment(wa6Var10);
                            wa6Var10.Z(1024);
                            break;
                        case 12:
                            wa6 wa6Var11 = new wa6();
                            eVar2.presentFragment(wa6Var11);
                            wa6Var11.Z(2048);
                            break;
                        case 13:
                            wa6 wa6Var12 = new wa6();
                            eVar2.presentFragment(wa6Var12);
                            while (true) {
                                ArrayList arrayList = wa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((qa6) arrayList.get(i)).f) {
                                    wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                            io8 io8Var = new io8(eVar2, 0, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jj.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            io8 io8Var2 = new io8(eVar2, 11, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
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
            tv8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b58 = 27;
            tv8Var11 = new tv8(802, xd6.L0(2131746728), xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: pv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b58;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(28700);
                            wa6Var.Z(8200);
                            break;
                        case 1:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.a0(28700);
                            wa6Var2.Z(4112);
                            break;
                        case 2:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.Z(360928);
                            break;
                        case 3:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(360928);
                            wa6Var4.Z(32);
                            break;
                        case 4:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.a0(360928);
                            wa6Var5.Z(64);
                            break;
                        case 5:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(360928);
                            wa6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            wa6 wa6Var7 = new wa6();
                            eVar2.presentFragment(wa6Var7);
                            wa6Var7.a0(360928);
                            wa6Var7.Z(256);
                            break;
                        case 8:
                            wa6 wa6Var8 = new wa6();
                            eVar2.presentFragment(wa6Var8);
                            wa6Var8.a0(360928);
                            wa6Var8.Z(32768);
                            break;
                        case 9:
                            wa6 wa6Var9 = new wa6();
                            eVar2.presentFragment(wa6Var9);
                            wa6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            wa6 wa6Var10 = new wa6();
                            eVar2.presentFragment(wa6Var10);
                            wa6Var10.Z(1024);
                            break;
                        case 12:
                            wa6 wa6Var11 = new wa6();
                            eVar2.presentFragment(wa6Var11);
                            wa6Var11.Z(2048);
                            break;
                        case 13:
                            wa6 wa6Var12 = new wa6();
                            eVar2.presentFragment(wa6Var12);
                            while (true) {
                                ArrayList arrayList = wa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((qa6) arrayList.get(i)).f) {
                                    wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                            io8 io8Var = new io8(eVar2, 0, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jj.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            io8 io8Var2 = new io8(eVar2, 11, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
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
            tv8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            final byte b59 = 8;
            tv8Var12 = new tv8(803, xd6.L0(2131746685), xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: rv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b59;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            jr8 jr8Var = new jr8();
                            jr8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(jr8Var);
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
                            io8 io8Var = new io8(eVar2, 1, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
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
                            io8 io8Var2 = new io8(eVar2, 2, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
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
                            io8 io8Var3 = new io8(eVar2, 8, false);
                            io8Var3.G0();
                            eVar2.showDialog(io8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (wec.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new ak6(i));
                    }
                }
            });
        } else {
            tv8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            final byte b60 = 18;
            tv8Var13 = new tv8(804, xd6.L0(2131746733), xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: rv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b60;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            jr8 jr8Var = new jr8();
                            jr8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(jr8Var);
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
                            io8 io8Var = new io8(eVar2, 1, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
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
                            io8 io8Var2 = new io8(eVar2, 2, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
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
                            io8 io8Var3 = new io8(eVar2, 8, false);
                            io8Var3.G0();
                            eVar2.showDialog(io8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (wec.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new ak6(i));
                    }
                }
            });
        } else {
            tv8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b61 = 29;
            tv8Var14 = new tv8(805, xd6.L0(2131746683), xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: rv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b61;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            jr8 jr8Var = new jr8();
                            jr8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(jr8Var);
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
                            io8 io8Var = new io8(eVar2, 1, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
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
                            io8 io8Var2 = new io8(eVar2, 2, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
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
                            io8 io8Var3 = new io8(eVar2, 8, false);
                            io8Var3.G0();
                            eVar2.showDialog(io8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (wec.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new ak6(i));
                    }
                }
            });
        } else {
            tv8Var14 = null;
        }
        tv8 tv8Var121 = F(currentAccount, 3) ? new tv8(806, xd6.L0(2131746713), xd6.L0(2131743876), R.drawable.msg_settings_premium, new sv8(eVar, (byte) 10)) : null;
        tv8 tv8Var122 = F(currentAccount, 4) ? new tv8(807, xd6.L0(2131746704), xd6.L0(2131743876), R.drawable.msg_settings_premium, new sv8(eVar, (byte) 21)) : null;
        tv8 tv8Var123 = F(currentAccount, 5) ? new tv8(808, xd6.L0(2131746697), xd6.L0(2131743876), R.drawable.msg_settings_premium, new bw1(eVar, (byte) 16)) : null;
        if (F(currentAccount, 9)) {
            final byte b62 = 8;
            tv8Var15 = new tv8(809, xd6.L0(2131746746), xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: ov8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b622 = b62;
                    e eVar2 = eVar;
                    switch (b622) {
                        case 0:
                        case 1:
                            jl9.n(0, eVar2);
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
                            io8 io8Var = new io8(eVar2, 9, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(3);
                            wa6Var.Z(2);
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
                            eVar2.presentFragment(new b89());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            io8 io8Var2 = new io8(eVar2, 6, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
                            break;
                        case 19:
                            io8 io8Var3 = new io8(eVar2, 7, false);
                            io8Var3.G0();
                            eVar2.showDialog(io8Var3);
                            break;
                        case 20:
                            io8 io8Var4 = new io8(eVar2, 10, false);
                            io8Var4.G0();
                            eVar2.showDialog(io8Var4);
                            break;
                        case 21:
                            io8 io8Var5 = new io8(eVar2, 12, false);
                            io8Var5.G0();
                            eVar2.showDialog(io8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new wa6());
                            break;
                        case 23:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.Z(3);
                            break;
                        case 24:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.a0(3);
                            wa6Var3.Z(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(3);
                            wa6Var4.Z(2);
                            break;
                        case 27:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.Z(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(28700);
                            wa6Var6.Z(16388);
                            break;
                    }
                }
            });
        } else {
            tv8Var15 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b63 = 18;
            tv8Var16 = new tv8(810, xd6.L0(2131746708), xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: ov8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b622 = b63;
                    e eVar2 = eVar;
                    switch (b622) {
                        case 0:
                        case 1:
                            jl9.n(0, eVar2);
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
                            io8 io8Var = new io8(eVar2, 9, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(3);
                            wa6Var.Z(2);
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
                            eVar2.presentFragment(new b89());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            io8 io8Var2 = new io8(eVar2, 6, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
                            break;
                        case 19:
                            io8 io8Var3 = new io8(eVar2, 7, false);
                            io8Var3.G0();
                            eVar2.showDialog(io8Var3);
                            break;
                        case 20:
                            io8 io8Var4 = new io8(eVar2, 10, false);
                            io8Var4.G0();
                            eVar2.showDialog(io8Var4);
                            break;
                        case 21:
                            io8 io8Var5 = new io8(eVar2, 12, false);
                            io8Var5.G0();
                            eVar2.showDialog(io8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new wa6());
                            break;
                        case 23:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.Z(3);
                            break;
                        case 24:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.a0(3);
                            wa6Var3.Z(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(3);
                            wa6Var4.Z(2);
                            break;
                        case 27:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.Z(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(28700);
                            wa6Var6.Z(16388);
                            break;
                    }
                }
            });
        } else {
            tv8Var16 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b64 = 19;
            tv8Var17 = new tv8(811, xd6.L0(2131746743), xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: ov8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b622 = b64;
                    e eVar2 = eVar;
                    switch (b622) {
                        case 0:
                        case 1:
                            jl9.n(0, eVar2);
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
                            io8 io8Var = new io8(eVar2, 9, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(3);
                            wa6Var.Z(2);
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
                            eVar2.presentFragment(new b89());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            io8 io8Var2 = new io8(eVar2, 6, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
                            break;
                        case 19:
                            io8 io8Var3 = new io8(eVar2, 7, false);
                            io8Var3.G0();
                            eVar2.showDialog(io8Var3);
                            break;
                        case 20:
                            io8 io8Var4 = new io8(eVar2, 10, false);
                            io8Var4.G0();
                            eVar2.showDialog(io8Var4);
                            break;
                        case 21:
                            io8 io8Var5 = new io8(eVar2, 12, false);
                            io8Var5.G0();
                            eVar2.showDialog(io8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new wa6());
                            break;
                        case 23:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.Z(3);
                            break;
                        case 24:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.a0(3);
                            wa6Var3.Z(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(3);
                            wa6Var4.Z(2);
                            break;
                        case 27:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.Z(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(28700);
                            wa6Var6.Z(16388);
                            break;
                    }
                }
            });
        } else {
            tv8Var17 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b65 = 20;
            tv8Var18 = new tv8(812, xd6.L0(2131746741), xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: ov8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b622 = b65;
                    e eVar2 = eVar;
                    switch (b622) {
                        case 0:
                        case 1:
                            jl9.n(0, eVar2);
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
                            io8 io8Var = new io8(eVar2, 9, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(3);
                            wa6Var.Z(2);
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
                            eVar2.presentFragment(new b89());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            io8 io8Var2 = new io8(eVar2, 6, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
                            break;
                        case 19:
                            io8 io8Var3 = new io8(eVar2, 7, false);
                            io8Var3.G0();
                            eVar2.showDialog(io8Var3);
                            break;
                        case 20:
                            io8 io8Var4 = new io8(eVar2, 10, false);
                            io8Var4.G0();
                            eVar2.showDialog(io8Var4);
                            break;
                        case 21:
                            io8 io8Var5 = new io8(eVar2, 12, false);
                            io8Var5.G0();
                            eVar2.showDialog(io8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new wa6());
                            break;
                        case 23:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.Z(3);
                            break;
                        case 24:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.a0(3);
                            wa6Var3.Z(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(3);
                            wa6Var4.Z(2);
                            break;
                        case 27:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.Z(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(28700);
                            wa6Var6.Z(16388);
                            break;
                    }
                }
            });
        } else {
            tv8Var18 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b66 = 21;
            tv8Var19 = new tv8(813, xd6.L0(2131746725), xd6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: ov8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b622 = b66;
                    e eVar2 = eVar;
                    switch (b622) {
                        case 0:
                        case 1:
                            jl9.n(0, eVar2);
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
                            io8 io8Var = new io8(eVar2, 9, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new hs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(3);
                            wa6Var.Z(2);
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
                            eVar2.presentFragment(new b89());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            io8 io8Var2 = new io8(eVar2, 6, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
                            break;
                        case 19:
                            io8 io8Var3 = new io8(eVar2, 7, false);
                            io8Var3.G0();
                            eVar2.showDialog(io8Var3);
                            break;
                        case 20:
                            io8 io8Var4 = new io8(eVar2, 10, false);
                            io8Var4.G0();
                            eVar2.showDialog(io8Var4);
                            break;
                        case 21:
                            io8 io8Var5 = new io8(eVar2, 12, false);
                            io8Var5.G0();
                            eVar2.showDialog(io8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new wa6());
                            break;
                        case 23:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.Z(3);
                            break;
                        case 24:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.a0(3);
                            wa6Var3.Z(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(3);
                            wa6Var4.Z(2);
                            break;
                        case 27:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.Z(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(28700);
                            wa6Var6.Z(16388);
                            break;
                    }
                }
            });
        } else {
            tv8Var19 = null;
        }
        final byte b67 = 22;
        tv8 tv8Var124 = new tv8(900, xd6.L0(2131746787), null, R.drawable.msg2_battery, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b67;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var124.h = "tg://settings/power-saving";
        final byte b68 = 23;
        tv8 tv8Var125 = new tv8(901, xd6.L0(2131748596), xd6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b68;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var125.h = "tg://settings/power-saving/stickers";
        final byte b69 = 24;
        tv8 tv8Var126 = new tv8(902, xd6.L0(2131748608), null, xd6.L0(2131746787), xd6.L0(2131748596), R.drawable.msg2_battery, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b69;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b70 = 26;
        tv8 tv8Var127 = new tv8(903, xd6.L0(2131748610), null, xd6.L0(2131746787), xd6.L0(2131748596), R.drawable.msg2_battery, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b70;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b71 = 27;
        tv8 tv8Var128 = new tv8(904, xd6.L0(2131748601), xd6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b71;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        tv8Var128.h = "tg://settings/power-saving/emoji";
        final byte b72 = 29;
        tv8 tv8Var129 = new tv8(905, xd6.L0(2131748608), null, xd6.L0(2131746787), xd6.L0(2131748601), R.drawable.msg2_battery, new Runnable() { // from class: ov8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b72;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        jl9.n(0, eVar2);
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
                        io8 io8Var = new io8(eVar2, 9, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new hs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(3);
                        wa6Var.Z(2);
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
                        eVar2.presentFragment(new b89());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        io8 io8Var2 = new io8(eVar2, 6, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
                        break;
                    case 19:
                        io8 io8Var3 = new io8(eVar2, 7, false);
                        io8Var3.G0();
                        eVar2.showDialog(io8Var3);
                        break;
                    case 20:
                        io8 io8Var4 = new io8(eVar2, 10, false);
                        io8Var4.G0();
                        eVar2.showDialog(io8Var4);
                        break;
                    case 21:
                        io8 io8Var5 = new io8(eVar2, 12, false);
                        io8Var5.G0();
                        eVar2.showDialog(io8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new wa6());
                        break;
                    case 23:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.Z(3);
                        break;
                    case 24:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.a0(3);
                        wa6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(3);
                        wa6Var4.Z(2);
                        break;
                    case 27:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(28700);
                        wa6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b73 = 0;
        tv8 tv8Var130 = new tv8(906, xd6.L0(2131748607), null, xd6.L0(2131746787), xd6.L0(2131748601), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b73;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8 tv8Var131 = new tv8(907, xd6.L0(2131748610), null, xd6.L0(2131746787), xd6.L0(2131748601), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b74;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8 tv8Var132 = new tv8(908, xd6.L0(2131748602), xd6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b75;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var132.h = "tg://settings/power-saving/effects";
        final byte b76 = 3;
        tv8 tv8Var133 = new tv8(909, xd6.L0(2131748605), null, xd6.L0(2131746787), xd6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b76;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var133.h = "tg://settings/power-saving/background";
        final byte b77 = 4;
        tv8 tv8Var134 = new tv8(910, xd6.L0(2131748593), null, xd6.L0(2131746787), xd6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b77;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8 tv8Var135 = new tv8(911, xd6.L0(2131748597), null, xd6.L0(2131746787), xd6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b78;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        if (qia.o() >= 1) {
            final byte b79 = 7;
            tv8Var20 = new tv8(lq7.w5, xd6.L0(2131748604), null, xd6.L0(2131746787), xd6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: pv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b79;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(28700);
                            wa6Var.Z(8200);
                            break;
                        case 1:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.a0(28700);
                            wa6Var2.Z(4112);
                            break;
                        case 2:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.Z(360928);
                            break;
                        case 3:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(360928);
                            wa6Var4.Z(32);
                            break;
                        case 4:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.a0(360928);
                            wa6Var5.Z(64);
                            break;
                        case 5:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(360928);
                            wa6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            wa6 wa6Var7 = new wa6();
                            eVar2.presentFragment(wa6Var7);
                            wa6Var7.a0(360928);
                            wa6Var7.Z(256);
                            break;
                        case 8:
                            wa6 wa6Var8 = new wa6();
                            eVar2.presentFragment(wa6Var8);
                            wa6Var8.a0(360928);
                            wa6Var8.Z(32768);
                            break;
                        case 9:
                            wa6 wa6Var9 = new wa6();
                            eVar2.presentFragment(wa6Var9);
                            wa6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            wa6 wa6Var10 = new wa6();
                            eVar2.presentFragment(wa6Var10);
                            wa6Var10.Z(1024);
                            break;
                        case 12:
                            wa6 wa6Var11 = new wa6();
                            eVar2.presentFragment(wa6Var11);
                            wa6Var11.Z(2048);
                            break;
                        case 13:
                            wa6 wa6Var12 = new wa6();
                            eVar2.presentFragment(wa6Var12);
                            while (true) {
                                ArrayList arrayList = wa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((qa6) arrayList.get(i)).f) {
                                    wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                            io8 io8Var = new io8(eVar2, 0, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jj.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            io8 io8Var2 = new io8(eVar2, 11, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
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
            tv8Var20 = null;
        }
        final byte b80 = 8;
        tv8 tv8Var136 = new tv8(912, xd6.L0(2131748598), null, xd6.L0(2131746787), xd6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b80;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8 tv8Var137 = new tv8(913, xd6.L0(2131748603), xd6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var137.h = "tg://settings/power-saving/call-animations";
        final byte b82 = 11;
        tv8 tv8Var138 = new tv8(lq7.q3, xd6.L0(2131748606), xd6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var138.h = "tg://settings/power-saving/videos";
        final byte b83 = 12;
        tv8 tv8Var139 = new tv8(lq7.p3, xd6.L0(2131748609), xd6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var139.h = "tg://settings/power-saving/gifs";
        final byte b84 = 13;
        tv8 tv8Var140 = new tv8(914, xd6.L0(2131748592), xd6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var140.h = "tg://settings/power-saving/transitions";
        final byte b85 = 14;
        tv8 tv8Var141 = new tv8(400, xd6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var141.h = "tg://settings/language";
        final byte b86 = 15;
        tv8 tv8Var142 = new tv8(405, xd6.L0(2131745047), xd6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b86;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var142.h = "tg://settings/language/show-button";
        if (ef7.s1(currentAccount).j4.r()) {
            final byte b87 = 16;
            tv8 tv8Var143 = new tv8(406, xd6.L0(2131751315), xd6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: pv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b87;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            wa6 wa6Var = new wa6();
                            eVar2.presentFragment(wa6Var);
                            wa6Var.a0(28700);
                            wa6Var.Z(8200);
                            break;
                        case 1:
                            wa6 wa6Var2 = new wa6();
                            eVar2.presentFragment(wa6Var2);
                            wa6Var2.a0(28700);
                            wa6Var2.Z(4112);
                            break;
                        case 2:
                            wa6 wa6Var3 = new wa6();
                            eVar2.presentFragment(wa6Var3);
                            wa6Var3.Z(360928);
                            break;
                        case 3:
                            wa6 wa6Var4 = new wa6();
                            eVar2.presentFragment(wa6Var4);
                            wa6Var4.a0(360928);
                            wa6Var4.Z(32);
                            break;
                        case 4:
                            wa6 wa6Var5 = new wa6();
                            eVar2.presentFragment(wa6Var5);
                            wa6Var5.a0(360928);
                            wa6Var5.Z(64);
                            break;
                        case 5:
                            wa6 wa6Var6 = new wa6();
                            eVar2.presentFragment(wa6Var6);
                            wa6Var6.a0(360928);
                            wa6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            wa6 wa6Var7 = new wa6();
                            eVar2.presentFragment(wa6Var7);
                            wa6Var7.a0(360928);
                            wa6Var7.Z(256);
                            break;
                        case 8:
                            wa6 wa6Var8 = new wa6();
                            eVar2.presentFragment(wa6Var8);
                            wa6Var8.a0(360928);
                            wa6Var8.Z(32768);
                            break;
                        case 9:
                            wa6 wa6Var9 = new wa6();
                            eVar2.presentFragment(wa6Var9);
                            wa6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            wa6 wa6Var10 = new wa6();
                            eVar2.presentFragment(wa6Var10);
                            wa6Var10.Z(1024);
                            break;
                        case 12:
                            wa6 wa6Var11 = new wa6();
                            eVar2.presentFragment(wa6Var11);
                            wa6Var11.Z(2048);
                            break;
                        case 13:
                            wa6 wa6Var12 = new wa6();
                            eVar2.presentFragment(wa6Var12);
                            while (true) {
                                ArrayList arrayList = wa6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((qa6) arrayList.get(i)).f) {
                                    wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                            io8 io8Var = new io8(eVar2, 0, false);
                            io8Var.G0();
                            eVar2.showDialog(io8Var);
                            break;
                        case 18:
                            eVar2.showDialog(jj.R(eVar2, null));
                            break;
                        case 19:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                            break;
                        case 20:
                            n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            io8 io8Var2 = new io8(eVar2, 11, false);
                            io8Var2.G0();
                            eVar2.showDialog(io8Var2);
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
            tv8Var143.h = "tg://settings/language/do-not-translate";
            tv8Var41 = tv8Var143;
        }
        final byte b88 = 18;
        tv8 tv8Var144 = new tv8(402, xd6.L0(2131753971), xd6.L0(2131745199), R.drawable.msg2_help, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b88;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var144.h = "tg://settings/ask-question";
        final byte b89 = 19;
        tv8 tv8Var145 = new tv8(403, xd6.L0(2131743887), xd6.L0(2131745199), R.drawable.msg2_help, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b89;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var145.h = "tg://settings/faq";
        final byte b90 = 20;
        tv8 tv8Var146 = new tv8(404, xd6.L0(2131746504), xd6.L0(2131745199), R.drawable.msg2_help, new Runnable() { // from class: pv8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b90;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        wa6 wa6Var = new wa6();
                        eVar2.presentFragment(wa6Var);
                        wa6Var.a0(28700);
                        wa6Var.Z(8200);
                        break;
                    case 1:
                        wa6 wa6Var2 = new wa6();
                        eVar2.presentFragment(wa6Var2);
                        wa6Var2.a0(28700);
                        wa6Var2.Z(4112);
                        break;
                    case 2:
                        wa6 wa6Var3 = new wa6();
                        eVar2.presentFragment(wa6Var3);
                        wa6Var3.Z(360928);
                        break;
                    case 3:
                        wa6 wa6Var4 = new wa6();
                        eVar2.presentFragment(wa6Var4);
                        wa6Var4.a0(360928);
                        wa6Var4.Z(32);
                        break;
                    case 4:
                        wa6 wa6Var5 = new wa6();
                        eVar2.presentFragment(wa6Var5);
                        wa6Var5.a0(360928);
                        wa6Var5.Z(64);
                        break;
                    case 5:
                        wa6 wa6Var6 = new wa6();
                        eVar2.presentFragment(wa6Var6);
                        wa6Var6.a0(360928);
                        wa6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        wa6 wa6Var7 = new wa6();
                        eVar2.presentFragment(wa6Var7);
                        wa6Var7.a0(360928);
                        wa6Var7.Z(256);
                        break;
                    case 8:
                        wa6 wa6Var8 = new wa6();
                        eVar2.presentFragment(wa6Var8);
                        wa6Var8.a0(360928);
                        wa6Var8.Z(32768);
                        break;
                    case 9:
                        wa6 wa6Var9 = new wa6();
                        eVar2.presentFragment(wa6Var9);
                        wa6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        wa6 wa6Var10 = new wa6();
                        eVar2.presentFragment(wa6Var10);
                        wa6Var10.Z(1024);
                        break;
                    case 12:
                        wa6 wa6Var11 = new wa6();
                        eVar2.presentFragment(wa6Var11);
                        wa6Var11.Z(2048);
                        break;
                    case 13:
                        wa6 wa6Var12 = new wa6();
                        eVar2.presentFragment(wa6Var12);
                        while (true) {
                            ArrayList arrayList = wa6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((qa6) arrayList.get(i)).f) {
                                wa6Var12.b.i1(new wg(wa6Var12, i, (byte) 11), 700, true);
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
                        io8 io8Var = new io8(eVar2, 0, false);
                        io8Var.G0();
                        eVar2.showDialog(io8Var);
                        break;
                    case 18:
                        eVar2.showDialog(jj.R(eVar2, null));
                        break;
                    case 19:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131743885, null));
                        break;
                    case 20:
                        n01.u(eVar2.getParentActivity(), xd6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        io8 io8Var2 = new io8(eVar2, 11, false);
                        io8Var2.G0();
                        eVar2.showDialog(io8Var2);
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
        tv8Var146.h = "tg://settings/privacy-policy";
        return new tv8[]{tv8Var21, tv8Var22, tv8Var23, tv8Var24, tv8Var25, tv8Var26, tv8Var27, tv8Var28, tv8Var29, tv8Var30, tv8Var31, tv8Var32, tv8Var33, tv8Var34, tv8Var35, tv8Var36, tv8Var37, tv8Var, tv8Var39, tv8Var40, tv8Var2, tv8Var42, tv8Var43, tv8Var44, tv8Var45, tv8Var46, tv8Var47, tv8Var48, tv8Var49, tv8Var50, tv8Var3, tv8Var4, tv8Var52, tv8Var53, tv8Var54, tv8Var55, tv8Var56, tv8Var57, tv8Var58, tv8Var59, tv8Var60, tv8Var61, tv8Var62, tv8Var63, tv8Var64, tv8Var65, tv8Var66, tv8Var67, tv8Var68, tv8Var69, tv8Var70, tv8Var71, tv8Var72, tv8Var73, tv8Var74, tv8Var75, tv8Var76, tv8Var77, tv8Var78, tv8Var79, tv8Var80, tv8Var81, tv8Var82, tv8Var83, tv8Var84, tv8Var85, tv8Var86, tv8Var87, tv8Var88, tv8Var89, tv8Var90, tv8Var91, tv8Var92, tv8Var93, tv8Var94, tv8Var95, tv8Var96, tv8Var97, tv8Var98, tv8Var99, tv8Var100, tv8Var101, tv8Var102, tv8Var103, tv8Var104, tv8Var105, tv8Var106, tv8Var107, tv8Var108, tv8Var109, tv8Var110, tv8Var6, tv8Var112, tv8Var7, tv8Var114, tv8Var8, tv8Var116, tv8Var117, tv8Var118, tv8Var119, tv8Var5, tv8Var9, tv8Var10, tv8Var11, tv8Var12, tv8Var13, tv8Var14, tv8Var121, tv8Var122, tv8Var123, tv8Var15, tv8Var16, tv8Var17, tv8Var18, tv8Var19, tv8Var124, tv8Var125, tv8Var126, tv8Var127, tv8Var128, tv8Var129, tv8Var130, tv8Var131, tv8Var132, tv8Var133, tv8Var134, tv8Var135, tv8Var20, tv8Var136, tv8Var137, tv8Var138, tv8Var139, tv8Var140, tv8Var141, tv8Var142, tv8Var41, tv8Var144, tv8Var145, tv8Var146};
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 0;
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
            se4.w(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof tv8) {
                ((tv8) obj2).g = i;
            } else if (obj2 instanceof re7) {
                ((re7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ef7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = ef7.s1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(ef7.s1(i).i2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = xd6.M0(2131743885, null);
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
            gp3 gp3Var = Utilities.g;
            er8 er8Var = new er8(this, str, (byte) 19);
            this.y = er8Var;
            gp3Var.d(er8Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(xd6.M0(2131745197, null));
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        f();
    }

    public final void J() {
        String[] strArr;
        tv8 tv8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            tv8[] tv8VarArr = this.c;
            if (i >= tv8VarArr.length) {
                break;
            }
            tv8 tv8Var2 = tv8VarArr[i];
            if (tv8Var2 != null) {
                hashMap.put(Integer.valueOf(tv8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ef7.e1().getStringSet("settingsSearchRecent2", null);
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
                        re7 re7Var = new re7(readString, strArr, serializedData.readString(false));
                        re7Var.d = readInt32;
                        arrayList.add(re7Var);
                    } else if (readInt322 == 1 && (tv8Var = (tv8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        tv8Var.g = readInt32;
                        arrayList.add(tv8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new xo7(this, (byte) 10));
    }

    @Override // xa9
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

    @Override // xa9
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

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((p75) view).setText(xd6.M0(2131745202, null));
                return;
            } else {
                if (i2 == 2) {
                    ((oh5) view).setText(xd6.M0(2131745189, null));
                    return;
                }
                return;
            }
        }
        xfa xfaVar = (xfa) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int k = ls2.k(1, i, arrayList);
                xfaVar.a((CharSequence) this.n.get(this.r.size() + k), ((re7) this.s.get(k)).b, true, k < this.r.size() - 1);
                return;
            } else {
                tv8 tv8Var = (tv8) arrayList.get(i);
                tv8 tv8Var2 = i > 0 ? (tv8) this.r.get(i - 1) : null;
                xfaVar.b((CharSequence) this.n.get(i), tv8Var.d, (tv8Var2 == null || tv8Var2.e != tv8Var.e) ? tv8Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int k2 = ls2.k(1, i, arrayList2);
            re7 re7Var = (re7) this.d.get(k2);
            xfaVar.a(re7Var.a, re7Var.b, true, k2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof tv8) {
            tv8 tv8Var3 = (tv8) obj;
            xfaVar.a(tv8Var3.a, tv8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof re7) {
            re7 re7Var2 = (re7) obj;
            xfaVar.a(re7Var2.a, re7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View oh5Var = i != 0 ? i != 1 ? new oh5(context, 16) : new p75(context, null) : new xfa(context);
        oh5Var.setLayoutParams(new gb9(-1, -2));
        return new ba9(oh5Var);
    }
}
