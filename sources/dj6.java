// default package

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_users_getUsers;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ dj6(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h89 h89Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        byte b4 = 0;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                g69 g69Var = profileActivity.R;
                if (g69Var != null) {
                    g69Var.l1(14);
                    profileActivity.H3(false);
                    break;
                }
                break;
            case 1:
                g69 g69Var2 = profileActivity.R;
                if (g69Var2 != null) {
                    g69Var2.l1(14);
                    profileActivity.H3(false);
                    break;
                }
                break;
            case 2:
                cn.h3(new dj6(profileActivity, b4), 200L);
                break;
            case 3:
                cn.h3(new dj6(profileActivity, b3), 200L);
                break;
            case 4:
                RectF rectF = ProfileActivity.o7;
                profileActivity.H3(true);
                break;
            case 5:
                RectF rectF2 = ProfileActivity.o7;
                TLRPC.UserFull userFull = profileActivity.z2;
                if (userFull != null) {
                    cn.g(qh7.i0(userFull.note, false));
                    b61.b0(profileActivity).i(uo6.M0(2131743643, null)).j();
                    break;
                }
                break;
            case 6:
                RectF rectF3 = ProfileActivity.o7;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.h1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new zy2(bundle, profileActivity.D0));
                break;
            case 7:
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.presentFragment(wx1.oa(profileActivity.h1));
                break;
            case 8:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.A3(false);
                break;
            case 9:
                RectF rectF6 = ProfileActivity.o7;
                profileActivity.presentFragment(new UserInfoActivity());
                break;
            case 10:
                RectF rectF7 = ProfileActivity.o7;
                profileActivity.A3(true);
                break;
            case 11:
                RectF rectF8 = ProfileActivity.o7;
                profileActivity.presentFragment(new o98());
                break;
            case 12:
                RectF rectF9 = ProfileActivity.o7;
                profileActivity.presentFragment(new aq6());
                break;
            case 13:
                RectF rectF10 = ProfileActivity.o7;
                profileActivity.presentFragment(new yh1(null));
                break;
            case 14:
                RectF rectF11 = ProfileActivity.o7;
                profileActivity.presentFragment(new UserInfoActivity());
                break;
            case 15:
                RectF rectF12 = ProfileActivity.o7;
                profileActivity.presentFragment(new x8(3));
                break;
            case 16:
                RectF rectF13 = ProfileActivity.o7;
                wi0 wi0Var = new wi0();
                wi0Var.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), wi0Var);
                break;
            case 17:
                RectF rectF14 = ProfileActivity.o7;
                profileActivity.k3(true);
                if (profileActivity.n2.isRunning()) {
                    profileActivity.n2.cancel();
                }
                profileActivity.L3(1.0f);
                break;
            case 18:
                RectF rectF15 = ProfileActivity.o7;
                profileActivity.N5.setVisibility(8);
                break;
            case 19:
                RectF rectF16 = ProfileActivity.o7;
                profileActivity.w4(false, false);
                break;
            case 20:
                RectF rectF17 = ProfileActivity.o7;
                profileActivity.a2();
                break;
            case 21:
                RectF rectF18 = ProfileActivity.o7;
                g69 g69Var3 = profileActivity.R;
                if (g69Var3 != null) {
                    g69Var3.S1(true);
                    profileActivity.R.G1();
                    break;
                }
                break;
            case 22:
                RectF rectF19 = ProfileActivity.o7;
                if (!profileActivity.a.g0() && (h89Var = profileActivity.d) != null) {
                    h89Var.f();
                    break;
                }
                break;
            case 23:
                RectF rectF20 = ProfileActivity.o7;
                cq7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
                tLMethod_users_getUsers.id.add(messagesController.s1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tLMethod_users_getUsers, new kk7(messagesController, b2));
                break;
            case 24:
                RectF rectF21 = ProfileActivity.o7;
                profileActivity.M1();
                break;
            case 25:
                RectF rectF22 = ProfileActivity.o7;
                profileActivity.w4(false, false);
                break;
            case 26:
                RectF rectF23 = ProfileActivity.o7;
                profileActivity.c3();
                break;
            case 27:
                RectF rectF24 = ProfileActivity.o7;
                profileActivity.getSendMessagesHelper().q0(cpa.b("/start", profileActivity.h1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
            default:
                RectF rectF25 = ProfileActivity.o7;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.i1);
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new ng9(bundle2));
                break;
        }
    }
}
