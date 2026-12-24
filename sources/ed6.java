// default package

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_users_getUsers;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ ed6(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n29 n29Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        byte b4 = 0;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                o09 o09Var = profileActivity.O;
                if (o09Var != null) {
                    o09Var.l1(14);
                    profileActivity.x3(false);
                    break;
                }
                break;
            case 1:
                o09 o09Var2 = profileActivity.O;
                if (o09Var2 != null) {
                    o09Var2.l1(14);
                    profileActivity.x3(false);
                    break;
                }
                break;
            case 2:
                bm.h3(new ed6(profileActivity, b4), 200L);
                break;
            case 3:
                bm.h3(new ed6(profileActivity, b3), 200L);
                break;
            case 4:
                RectF rectF = ProfileActivity.g7;
                profileActivity.x3(true);
                break;
            case 5:
                RectF rectF2 = ProfileActivity.g7;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null) {
                    bm.g(fc7.i0(userFull.note, false));
                    j41.b0(profileActivity).i(wi6.M0(2131743671, null)).j();
                    break;
                }
                break;
            case 6:
                RectF rectF3 = ProfileActivity.g7;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.e1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new qw2(bundle, profileActivity.A0));
                break;
            case 7:
                RectF rectF4 = ProfileActivity.g7;
                profileActivity.q3(false);
                break;
            case 8:
                RectF rectF5 = ProfileActivity.g7;
                profileActivity.presentFragment(new UserInfoActivity());
                break;
            case 9:
                RectF rectF6 = ProfileActivity.g7;
                profileActivity.q3(true);
                break;
            case 10:
                RectF rectF7 = ProfileActivity.g7;
                profileActivity.presentFragment(new y38());
                break;
            case 11:
                RectF rectF8 = ProfileActivity.g7;
                profileActivity.presentFragment(new bk6());
                break;
            case 12:
                RectF rectF9 = ProfileActivity.g7;
                profileActivity.presentFragment(new fg1(null));
                break;
            case 13:
                RectF rectF10 = ProfileActivity.g7;
                profileActivity.presentFragment(new UserInfoActivity());
                break;
            case 14:
                RectF rectF11 = ProfileActivity.g7;
                profileActivity.presentFragment(new x8(3));
                break;
            case 15:
                RectF rectF12 = ProfileActivity.g7;
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), kh0Var);
                break;
            case 16:
                RectF rectF13 = ProfileActivity.g7;
                profileActivity.b3(true);
                if (profileActivity.k2.isRunning()) {
                    profileActivity.k2.cancel();
                }
                profileActivity.B3(1.0f);
                break;
            case 17:
                RectF rectF14 = ProfileActivity.g7;
                profileActivity.F5.setVisibility(8);
                break;
            case 18:
                RectF rectF15 = ProfileActivity.g7;
                pk7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
                tLMethod_users_getUsers.id.add(messagesController.q1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tLMethod_users_getUsers, new ye7(messagesController, b2));
                break;
            case 19:
                RectF rectF16 = ProfileActivity.g7;
                profileActivity.m4(false, false);
                break;
            case 20:
                RectF rectF17 = ProfileActivity.g7;
                profileActivity.S1();
                break;
            case 21:
                RectF rectF18 = ProfileActivity.g7;
                o09 o09Var3 = profileActivity.O;
                if (o09Var3 != null) {
                    o09Var3.S1(true);
                    profileActivity.O.G1();
                    break;
                }
                break;
            case 22:
                RectF rectF19 = ProfileActivity.g7;
                if (!profileActivity.a.g0() && (n29Var = profileActivity.d) != null) {
                    n29Var.f();
                    break;
                }
                break;
            case 23:
                RectF rectF20 = ProfileActivity.g7;
                profileActivity.E1();
                break;
            case 24:
                RectF rectF21 = ProfileActivity.g7;
                profileActivity.m4(false, false);
                break;
            case 25:
                RectF rectF22 = ProfileActivity.g7;
                profileActivity.T2();
                break;
            case 26:
                RectF rectF23 = ProfileActivity.g7;
                profileActivity.getSendMessagesHelper().q0(nia.b("/start", profileActivity.e1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
            case 27:
                RectF rectF24 = ProfileActivity.g7;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new sa9(bundle2));
                break;
            case 28:
                RectF rectF25 = ProfileActivity.g7;
                profileActivity.getClass();
                profileActivity.presentFragment(new fg1(null));
                break;
            default:
                o09 o09Var4 = profileActivity.O;
                if (o09Var4 != null) {
                    o09Var4.l1(14);
                    profileActivity.x3(false);
                    break;
                }
                break;
        }
    }
}
