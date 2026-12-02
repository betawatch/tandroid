// default package

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ b96(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pw8 pw8Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 0;
        byte b4 = 1;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                zv8 zv8Var = profileActivity.O;
                if (zv8Var != null) {
                    zv8Var.f1(14);
                    profileActivity.k3(false);
                    break;
                }
                break;
            case 1:
                zv8 zv8Var2 = profileActivity.O;
                if (zv8Var2 != null) {
                    zv8Var2.f1(14);
                    profileActivity.k3(false);
                    break;
                }
                break;
            case 2:
                gl.e3(new b96(profileActivity, b3), 200L);
                break;
            case 3:
                gl.e3(new b96(profileActivity, b4), 200L);
                break;
            case 4:
                RectF rectF = ProfileActivity.Z6;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null) {
                    gl.g(z77.h0(userFull.note, false));
                    p31.b0(profileActivity).i(ue6.M0(2131743834, null)).j();
                    break;
                }
                break;
            case 5:
                RectF rectF2 = ProfileActivity.Z6;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.e1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new fv2(bundle, profileActivity.A0));
                break;
            case 6:
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity.d3(false);
                break;
            case 7:
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.presentFragment(new UserInfoActivity());
                break;
            case 8:
                RectF rectF5 = ProfileActivity.Z6;
                profileActivity.d3(true);
                break;
            case 9:
                RectF rectF6 = ProfileActivity.Z6;
                profileActivity.presentFragment(new dy7());
                break;
            case 10:
                RectF rectF7 = ProfileActivity.Z6;
                profileActivity.presentFragment(new zf6());
                break;
            case 11:
                RectF rectF8 = ProfileActivity.Z6;
                profileActivity.presentFragment(new jf1(null));
                break;
            case 12:
                RectF rectF9 = ProfileActivity.Z6;
                profileActivity.presentFragment(new UserInfoActivity());
                break;
            case 13:
                RectF rectF10 = ProfileActivity.Z6;
                profileActivity.presentFragment(new u8(3));
                break;
            case 14:
                RectF rectF11 = ProfileActivity.Z6;
                lg0 lg0Var = new lg0();
                lg0Var.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), lg0Var);
                break;
            case 15:
                RectF rectF12 = ProfileActivity.Z6;
                profileActivity.O2(true);
                if (profileActivity.k2.isRunning()) {
                    profileActivity.k2.cancel();
                }
                profileActivity.o3(1.0f);
                break;
            case 16:
                RectF rectF13 = ProfileActivity.Z6;
                profileActivity.E5.setVisibility(8);
                break;
            case 17:
                RectF rectF14 = ProfileActivity.Z6;
                profileActivity.Z3(false, false);
                break;
            case 18:
                RectF rectF15 = ProfileActivity.Z6;
                profileActivity.N1();
                break;
            case 19:
                RectF rectF16 = ProfileActivity.Z6;
                zv8 zv8Var3 = profileActivity.O;
                if (zv8Var3 != null) {
                    zv8Var3.N1(true);
                    profileActivity.O.C1();
                    break;
                }
                break;
            case 20:
                RectF rectF17 = ProfileActivity.Z6;
                if (!profileActivity.a.e0() && (pw8Var = profileActivity.d) != null) {
                    pw8Var.f();
                    break;
                }
                break;
            case 21:
                RectF rectF18 = ProfileActivity.Z6;
                profileActivity.z1();
                break;
            case 22:
                RectF rectF19 = ProfileActivity.Z6;
                profileActivity.Z3(false, false);
                break;
            case 23:
                RectF rectF20 = ProfileActivity.Z6;
                fg7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                tL_users_getUsers.id.add(messagesController.o1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tL_users_getUsers, new ra7(messagesController, b2));
                break;
            case 24:
                RectF rectF21 = ProfileActivity.Z6;
                profileActivity.G2();
                break;
            case 25:
                RectF rectF22 = ProfileActivity.Z6;
                profileActivity.getSendMessagesHelper().q0(mca.b("/start", profileActivity.e1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
            case 26:
                RectF rectF23 = ProfileActivity.Z6;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new l49(bundle2));
                break;
            case 27:
                RectF rectF24 = ProfileActivity.Z6;
                profileActivity.getClass();
                profileActivity.presentFragment(new jf1(null));
                break;
            case 28:
                profileActivity.k3(true);
                break;
            default:
                profileActivity.k3(true);
                break;
        }
    }
}
